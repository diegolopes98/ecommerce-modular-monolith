package dev.diegolopes.ecommerce.accountsquery.internal.persistence.seller;

import dev.diegolopes.ecommerce.accountsquery.domain.Seller;

public final class SellerEntityMapper {

    public static Seller toDomain(SellerQueryEntity entity) {
        return new Seller(entity.getId(), entity.getNickname(), entity.getReputationLevel());
    }

    private SellerEntityMapper() {
        throw new AssertionError("Cannot instantiate mapper class");
    }
}
