package dev.diegolopes.ecommerce.catalogquery.domain;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

public record ItemVariation(UUID id, UUID itemId, Map<String, String> attributes, BigDecimal price, Integer quantity,
                            String sku, String gtin) {
}
