package dev.diegolopes.ecommerce.infrastructure.exception;

import dev.diegolopes.ecommerce.infrastructure.logging.InfrastructureLogKey;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static net.logstash.logback.argument.StructuredArguments.kv;

@RestControllerAdvice
@Order(Ordered.LOWEST_PRECEDENCE)
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ConstraintViolationException.class)
    public ProblemDetail handleValidationException(ConstraintViolationException ex) {
        var violations = ex.getConstraintViolations().stream()
                .map(violation -> {
                    String propertyPath = violation.getPropertyPath().toString();
                    String message = violation.getMessage();
                    return propertyPath + ": " + message;
                })
                .toList();

        logger.warn("Validation error occurred",
                kv(InfrastructureLogKey.ERROR_TYPE, ex.getClass().getSimpleName()),
                kv(InfrastructureLogKey.ERROR_VIOLATIONS, violations),
                kv(InfrastructureLogKey.ERROR_MESSAGE, ex.getMessage())
        );

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Invalid request parameters"
        );
        problemDetail.setTitle("Validation Error");
        problemDetail.setProperty("violations", violations);

        return problemDetail;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGenericException(Exception ex) {
        logger.error("Unexpected error occurred",
                kv(InfrastructureLogKey.ERROR_TYPE, ex.getClass().getSimpleName()),
                kv(InfrastructureLogKey.ERROR_MESSAGE, ex.getMessage())
        );

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred"
        );
        problemDetail.setTitle("Internal Server Error");

        return problemDetail;
    }
}
