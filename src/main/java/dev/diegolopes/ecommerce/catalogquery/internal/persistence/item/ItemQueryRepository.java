package dev.diegolopes.ecommerce.catalogquery.internal.persistence.item;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ItemQueryRepository extends JpaRepository<ItemQueryEntity, UUID> {
    @EntityGraph(attributePaths = {"variations", "pictures"})
    @Cacheable(value = "items")
    Optional<ItemQueryEntity> findById(UUID id);
}
