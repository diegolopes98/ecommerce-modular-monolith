package dev.diegolopes.ecommerce.accountsquery.domain.driver;

import dev.diegolopes.ecommerce.accountsquery.domain.Seller;

import java.util.Optional;
import java.util.UUID;

public interface FindSellerById {
    Optional<Seller> execute(UUID sellerId);
}
