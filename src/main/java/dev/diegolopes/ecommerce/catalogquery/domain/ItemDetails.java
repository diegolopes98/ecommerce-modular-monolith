package dev.diegolopes.ecommerce.catalogquery.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ItemDetails(UUID id, ItemSeller seller, String title, String description, BigDecimal basePrice,
                          String currency, ItemCondition condition, List<ItemVariation> variations,
                          List<ItemPicture> pictures) {
}
