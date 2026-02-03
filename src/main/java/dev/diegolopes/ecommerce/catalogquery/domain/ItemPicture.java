package dev.diegolopes.ecommerce.catalogquery.domain;

import java.util.UUID;

public record ItemPicture(UUID id, UUID itemId, String url, Boolean isThumbnail) {
}
