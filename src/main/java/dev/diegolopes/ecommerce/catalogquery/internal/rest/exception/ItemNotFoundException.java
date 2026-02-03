package dev.diegolopes.ecommerce.catalogquery.internal.rest.exception;

import java.util.UUID;

public class ItemNotFoundException extends RuntimeException {

    private final UUID itemId;

    public ItemNotFoundException(UUID itemId) {
        super("Not found any item with id: " + itemId);
        this.itemId = itemId;
    }

    public UUID getItemId() {
        return itemId;
    }
}
