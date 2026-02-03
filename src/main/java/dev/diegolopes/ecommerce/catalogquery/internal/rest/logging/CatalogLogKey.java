package dev.diegolopes.ecommerce.catalogquery.internal.rest.logging;

public final class CatalogLogKey {

    public static final String ITEM_ID = "itemId";
    public static final String SELLER_ID = "sellerId";

    /**
     * TODO: Think in a better way to log error keys without duplicating infrastructure keys
     */
    public static final String ERROR_TYPE = "error.type";
    public static final String ERROR_MESSAGE = "error.message";

    private CatalogLogKey() {
        throw new AssertionError("Cannot instantiate utility class");
    }
}
