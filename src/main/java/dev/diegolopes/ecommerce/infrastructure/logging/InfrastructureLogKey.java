package dev.diegolopes.ecommerce.infrastructure.logging;

public final class InfrastructureLogKey {

    public static final String ERROR_TYPE = "error.type";
    public static final String ERROR_MESSAGE = "error.message";
    public static final String ERROR_VIOLATIONS = "error.violations";

    private InfrastructureLogKey() {
        throw new AssertionError("Cannot instantiate utility class");
    }
}
