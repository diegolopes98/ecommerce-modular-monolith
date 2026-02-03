package dev.diegolopes.ecommerce.catalogquery.domain.driven;

import dev.diegolopes.ecommerce.catalogquery.domain.ItemSeller;

import java.util.Optional;
import java.util.UUID;

public interface FindSellerByIdPort {
    Optional<ItemSeller> findById(UUID sellerId);
}
