package dev.diegolopes.ecommerce.catalogquery.internal;

import dev.diegolopes.ecommerce.catalogquery.domain.driver.FindItemDetailsById;
import dev.diegolopes.ecommerce.catalogquery.domain.driven.FindSellerByIdPort;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;
import dev.diegolopes.ecommerce.catalogquery.internal.persistence.item.ItemQueryEntity;
import dev.diegolopes.ecommerce.catalogquery.internal.persistence.item.ItemQueryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class FindItemDetailsByIdImpl implements FindItemDetailsById {

    private final ItemQueryRepository itemQueryRepository;
    private final FindSellerByIdPort findSellerByIdPort;

    public FindItemDetailsByIdImpl(
            final ItemQueryRepository itemQueryRepository,
            final FindSellerByIdPort findSellerByIdPort
    ) {
        this.itemQueryRepository = itemQueryRepository;
        this.findSellerByIdPort = findSellerByIdPort;
    }

    @Override
    public Optional<ItemDetails> execute(UUID itemId) {
        return this.itemQueryRepository.findById(itemId)
                .flatMap(itemEntity -> findSellerByIdPort.findById(itemEntity.getSellerId())
                        .map(seller -> ItemQueryEntity.toDomain(itemEntity, seller)));
    }
}
