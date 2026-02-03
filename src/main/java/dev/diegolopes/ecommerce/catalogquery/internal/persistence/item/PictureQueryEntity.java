package dev.diegolopes.ecommerce.catalogquery.internal.persistence.item;

import dev.diegolopes.ecommerce.catalogquery.domain.ItemPicture;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "pictures", schema = "catalog")
@Immutable
public class PictureQueryEntity {
    @Id
    private UUID id;
    @Column(name = "item_id", insertable = false, updatable = false)
    private UUID itemId;
    private String url;
    private Boolean isThumbnail;
    private Instant createdAt;
    private Instant updatedAt;


    protected PictureQueryEntity() {
    }

    public UUID getId() {
        return id;
    }

    public UUID getItemId() {
        return itemId;
    }

    public String getUrl() {
        return url;
    }

    public Boolean isThumbnail() {
        return isThumbnail;
    }

    public static ItemPicture toDomain(PictureQueryEntity entity) {
        return new ItemPicture(entity.getId(), entity.getItemId(), entity.getUrl(), entity.isThumbnail());
    }
}
