package dev.diegolopes.ecommerce.catalogquery.domain.driver;

import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;

import java.util.Optional;
import java.util.UUID;

public interface FindItemDetailsById {
    Optional<ItemDetails> execute(UUID itemId);
}
