package dev.diegolopes.ecommerce.catalogquery.internal.rest.exception;

import dev.diegolopes.ecommerce.catalogquery.internal.rest.logging.CatalogLogKey;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static net.logstash.logback.argument.StructuredArguments.kv;

@RestControllerAdvice(basePackages = "dev.diegolopes.ecommerce.catalogquery")
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CatalogExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(CatalogExceptionHandler.class);

    @ExceptionHandler(ItemNotFoundException.class)
    public ProblemDetail handleItemNotFound(ItemNotFoundException ex) {
        logger.warn("Item not found",
                kv(CatalogLogKey.ITEM_ID, ex.getItemId()),
                kv(CatalogLogKey.ERROR_TYPE, ex.getClass().getSimpleName()),
                kv(CatalogLogKey.ERROR_MESSAGE, ex.getMessage())
        );

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                ex.getMessage()
        );
        problemDetail.setTitle("Item Not Found");
        problemDetail.setProperty("itemId", ex.getItemId().toString());

        return problemDetail;
    }
}
