package dev.diegolopes.ecommerce.accountsquery.internal.persistence.seller;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.repository.Repository;

import java.util.Optional;
import java.util.UUID;

public interface SellerQueryRepository extends Repository<SellerQueryEntity, UUID> {
    @Cacheable(value = "sellers")
    Optional<SellerQueryEntity> findById(UUID id);
}
