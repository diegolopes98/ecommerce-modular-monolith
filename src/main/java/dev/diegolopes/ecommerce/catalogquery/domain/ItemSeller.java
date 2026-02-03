package dev.diegolopes.ecommerce.catalogquery.domain;

import java.util.UUID;

public record ItemSeller(UUID id, String nickname, String reputationLevel) {
}
