package dev.diegolopes.ecommerce.catalogquery.internal.persistence.item;

import dev.diegolopes.ecommerce.catalogquery.domain.ItemCondition;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemSeller;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "items", schema = "catalog")
@Immutable
public class ItemQueryEntity {
    @Id
    private UUID id;

    private UUID sellerId;
    private String title;
    private String description;
    private BigDecimal basePrice;
    private String currency;
    private Instant createdAt;
    private Instant updatedAt;

    @Enumerated(EnumType.STRING)
    private ItemCondition condition;

    @OneToMany
    @JoinColumn(name = "item_id", insertable = false, updatable = false)
    private List<VariationQueryEntity> variations = new ArrayList<>();

    @OneToMany
    @JoinColumn(name = "item_id", insertable = false, updatable = false)
    private List<PictureQueryEntity> pictures = new ArrayList<>();

    protected ItemQueryEntity() {
    }

    public UUID getId() {
        return id;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public String getCurrency() {
        return currency;
    }

    public ItemCondition getCondition() {
        return condition;
    }

    public List<VariationQueryEntity> getVariations() {
        return variations;
    }

    public List<PictureQueryEntity> getPictures() {
        return pictures;
    }

    public static ItemDetails toDomain(ItemQueryEntity entity, ItemSeller seller) {
        return new ItemDetails(
                entity.getId(),
                seller,
                entity.getTitle(),
                entity.getDescription(),
                entity.getBasePrice(),
                entity.getCurrency(),
                entity.getCondition(),
                entity.getVariations().stream().map(VariationQueryEntity::toDomain).toList(),
                entity.getPictures().stream().map(PictureQueryEntity::toDomain).toList()
        );
    }
}
