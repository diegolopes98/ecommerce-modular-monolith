package dev.diegolopes.ecommerce.accountsquery.internal;

import dev.diegolopes.ecommerce.accountsquery.domain.driver.FindSellerById;
import dev.diegolopes.ecommerce.accountsquery.domain.Seller;
import dev.diegolopes.ecommerce.accountsquery.internal.persistence.seller.SellerQueryRepository;
import dev.diegolopes.ecommerce.accountsquery.internal.persistence.seller.SellerEntityMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class FindSellerByIdImpl implements FindSellerById {

    private final SellerQueryRepository repository;

    public FindSellerByIdImpl(SellerQueryRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Seller> execute(UUID sellerId) {
        return repository.findById(sellerId).map(SellerEntityMapper::toDomain);
    }
}
