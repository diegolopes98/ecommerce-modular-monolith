package dev.diegolopes.ecommerce.infrastructure.adapter;

import dev.diegolopes.ecommerce.accountsquery.domain.driver.FindSellerById;
import dev.diegolopes.ecommerce.catalogquery.domain.driven.FindSellerByIdPort;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemSeller;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class FindSellerByIdLocalAdapter implements FindSellerByIdPort {

    private final FindSellerById findSellerById;

    public FindSellerByIdLocalAdapter(FindSellerById findSellerById) {
        this.findSellerById = findSellerById;
    }

    @Override
    public Optional<ItemSeller> findById(UUID sellerId) {
        return findSellerById.execute(sellerId).map(seller -> new ItemSeller(
                seller.id(),
                seller.nickname(),
                seller.reputationLevel()
        ));
    }
}
