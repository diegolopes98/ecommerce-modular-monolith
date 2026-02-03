package dev.diegolopes.ecommerce.accountsquery.internal.persistence.seller;

import dev.diegolopes.ecommerce.Fixture;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemSeller;
import dev.diegolopes.ecommerce.infrastructure.config.AbstractPostgresIntegrationTest;
import dev.diegolopes.ecommerce.infrastructure.config.TestDataHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class SellerQueryRepositoryIntegrationTest extends AbstractPostgresIntegrationTest {

    @Autowired
    private SellerQueryRepository sellerQueryRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private TestDataHelper testDataHelper;

    private ItemSeller expectedSeller;

    @BeforeEach
    void setUp() {
        expectedSeller = Fixture.itemSeller();
        testDataHelper.setUpSeller(expectedSeller);
    }

    @AfterEach
    void tearDown() {
        testDataHelper.tearDownSeller(expectedSeller.id());
    }

    @Test
    void shouldFindSellerById() {
        Optional<SellerQueryEntity> result = sellerQueryRepository.findById(expectedSeller.id());

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(expectedSeller.id());
        assertThat(result.get().getNickname()).isEqualTo(expectedSeller.nickname());
        assertThat(result.get().getReputationLevel()).isEqualTo(expectedSeller.reputationLevel());
    }

    @Test
    void shouldReturnEmptyWhenSellerNotFound() {
        Optional<SellerQueryEntity> result = sellerQueryRepository.findById(Fixture.id());
        assertThat(result).isEmpty();
    }
}
