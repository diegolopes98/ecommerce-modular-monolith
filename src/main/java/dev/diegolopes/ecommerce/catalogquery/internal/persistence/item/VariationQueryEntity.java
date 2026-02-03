package dev.diegolopes.ecommerce.catalogquery.internal.persistence.item;

import dev.diegolopes.ecommerce.catalogquery.domain.ItemVariation;
import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "variations", schema = "catalog")
@Immutable
public class VariationQueryEntity {
    @Id
    private UUID id;
    @Column(name = "item_id", insertable = false, updatable = false)
    private UUID itemId;
    @Type(JsonBinaryType.class)
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "attributes", columnDefinition = "jsonb")
    private Map<String, String> attributes;
    private BigDecimal price;
    private Integer quantity;
    private String sku;
    private String gtin;
    private Instant createdAt;
    private Instant updatedAt;

    protected VariationQueryEntity() {
    }

    public UUID getId() {
        return id;
    }

    public UUID getItemId() {
        return itemId;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getSku() {
        return sku;
    }

    public String getGtin() {
        return gtin;
    }

    public static ItemVariation toDomain(VariationQueryEntity entity) {
        return new ItemVariation(
                entity.getId(),
                entity.getItemId(),
                entity.getAttributes(),
                entity.getPrice(),
                entity.getQuantity(),
                entity.getSku(),
                entity.getGtin()
        );
    }
}
