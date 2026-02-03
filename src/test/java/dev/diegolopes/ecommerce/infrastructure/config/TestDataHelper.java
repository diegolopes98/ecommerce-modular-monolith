package dev.diegolopes.ecommerce.infrastructure.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemPicture;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemSeller;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemVariation;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

public class TestDataHelper {

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public TestDataHelper(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = new ObjectMapper();
    }

    public void setUpSeller(ItemSeller seller) {
        jdbcTemplate.update(
                "INSERT INTO accounts.sellers (id, nickname, reputation_level, created_at, updated_at) VALUES (?, ?, ?, ?, ?)",
                seller.id(),
                seller.nickname(),
                seller.reputationLevel(),
                Timestamp.from(Instant.now()),
                Timestamp.from(Instant.now())
        );
    }

    public void tearDownSeller(UUID sellerId) {
        jdbcTemplate.update("DELETE FROM accounts.sellers WHERE id = ?", sellerId);
    }

    public void setUpItemDetails(ItemDetails itemDetails) {
        jdbcTemplate.update(
                "INSERT INTO catalog.items (id, seller_id, title, description, base_price, currency, condition, variation_axes, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, CAST(? AS catalog.condition), ?::jsonb, ?, ?)",
                itemDetails.id(),
                itemDetails.seller().id(),
                itemDetails.title(),
                itemDetails.description(),
                itemDetails.basePrice(),
                itemDetails.currency(),
                itemDetails.condition().name(),
                "[]",
                Timestamp.from(Instant.now()),
                Timestamp.from(Instant.now())
        );

        itemDetails.variations().forEach(this::setUpVariation);
        itemDetails.pictures().forEach(this::setUpPicture);
    }

    public void tearDownItemDetails(UUID itemId) {
        tearDownVariations(itemId);
        tearDownPictures(itemId);
        jdbcTemplate.update("DELETE FROM catalog.items WHERE id = ?", itemId);
    }

    public void setUpVariation(ItemVariation variation) {
        try {
            String attributesJson = objectMapper.writeValueAsString(variation.attributes());
            jdbcTemplate.update(
                    "INSERT INTO catalog.variations (id, item_id, attributes, price, quantity, sku, gtin, created_at, updated_at) VALUES (?, ?, ?::jsonb, ?, ?, ?, ?, ?, ?)",
                    variation.id(),
                    variation.itemId(),
                    attributesJson,
                    variation.price(),
                    variation.quantity(),
                    variation.sku(),
                    variation.gtin(),
                    Timestamp.from(Instant.now()),
                    Timestamp.from(Instant.now())
            );
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public void tearDownVariations(UUID itemId) {
        jdbcTemplate.update("DELETE FROM catalog.variations WHERE item_id = ?", itemId);
    }

    public void setUpPicture(ItemPicture picture) {
        jdbcTemplate.update(
                "INSERT INTO catalog.pictures (id, item_id, url, is_thumbnail, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?)",
                picture.id(),
                picture.itemId(),
                picture.url(),
                picture.isThumbnail(),
                Timestamp.from(Instant.now()),
                Timestamp.from(Instant.now())
        );
    }

    public void tearDownPictures(UUID itemId) {
        jdbcTemplate.update("DELETE FROM catalog.pictures WHERE item_id = ?", itemId);
    }
}
