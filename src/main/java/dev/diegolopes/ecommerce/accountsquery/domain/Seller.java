package dev.diegolopes.ecommerce.accountsquery.domain;

import java.util.UUID;

public record Seller(UUID id, String nickname, String reputationLevel) {
}
