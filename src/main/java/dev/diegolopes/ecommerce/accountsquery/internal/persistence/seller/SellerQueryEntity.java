package dev.diegolopes.ecommerce.accountsquery.internal.persistence.seller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "sellers", schema = "accounts")
@Immutable
public class SellerQueryEntity {
    @Id
    private UUID id;
    private String nickname;
    private String reputationLevel;
    private Instant createdAt;
    private Instant updatedAt;

    protected SellerQueryEntity() {
    }

    public UUID getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public String getReputationLevel() {
        return reputationLevel;
    }
}
