package dev.diegolopes.ecommerce.catalogquery.internal.persistence.item;

import dev.diegolopes.ecommerce.Fixture;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;
import dev.diegolopes.ecommerce.infrastructure.config.AbstractPostgresIntegrationTest;
import dev.diegolopes.ecommerce.infrastructure.config.TestDataHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class ItemQueryRepositoryIntegrationTest extends AbstractPostgresIntegrationTest {

    @Autowired
    private ItemQueryRepository itemQueryRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private TestDataHelper testDataHelper;

    private ItemDetails expectedItemDetails;

    @BeforeEach
    void setUp() {
        expectedItemDetails = Fixture.itemDetails();
        testDataHelper.setUpItemDetails(expectedItemDetails);
        testDataHelper.setUpSeller(expectedItemDetails.seller());
    }

    @AfterEach
    void tearDown() {
        testDataHelper.tearDownSeller(expectedItemDetails.seller().id());
        testDataHelper.tearDownItemDetails(expectedItemDetails.id());
    }

    @Test
    void shouldFindItemById() {
        Optional<ItemQueryEntity> result = itemQueryRepository.findById(expectedItemDetails.id());

        // assert item core
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(expectedItemDetails.id());
        assertThat(result.get().getSellerId()).isEqualTo(expectedItemDetails.seller().id());
        assertThat(result.get().getTitle()).isEqualTo(expectedItemDetails.title());
        assertThat(result.get().getDescription()).isEqualTo(expectedItemDetails.description());
        assertThat(result.get().getBasePrice()).isEqualByComparingTo(expectedItemDetails.basePrice());
        assertThat(result.get().getCurrency()).isEqualTo(expectedItemDetails.currency());
        assertThat(result.get().getCondition()).isEqualTo(expectedItemDetails.condition());

        // assert pictures
        assertThat(result).isPresent();
        assertThat(result.get().getPictures()).isNotEmpty();
        assertThat(result.get().getPictures()).hasSize(expectedItemDetails.pictures().size());
        assertThat(result.get().getPictures().getFirst().getId()).isEqualTo(expectedItemDetails.pictures().getFirst().id());
        assertThat(result.get().getPictures().getFirst().getUrl()).isEqualTo(expectedItemDetails.pictures().getFirst().url());
        assertThat(result.get().getPictures().getFirst().isThumbnail()).isEqualTo(expectedItemDetails.pictures().getFirst().isThumbnail());

        // assert variations
        assertThat(result).isPresent();
        assertThat(result.get().getVariations()).isNotEmpty();
        assertThat(result.get().getVariations()).hasSize(expectedItemDetails.variations().size());
        assertThat(result.get().getVariations().getFirst().getId()).isEqualTo(expectedItemDetails.variations().getFirst().id());
        assertThat(result.get().getVariations().getFirst().getPrice()).isEqualByComparingTo(expectedItemDetails.variations().getFirst().price());
        assertThat(result.get().getVariations().getFirst().getQuantity()).isEqualTo(expectedItemDetails.variations().getFirst().quantity());
        assertThat(result.get().getVariations().getFirst().getSku()).isEqualTo(expectedItemDetails.variations().getFirst().sku());
        assertThat(result.get().getVariations().getFirst().getGtin()).isEqualTo(expectedItemDetails.variations().getFirst().gtin());
    }

    @Test
    void shouldReturnEmptyWhenItemNotFound() {
        Optional<ItemQueryEntity> result = itemQueryRepository.findById(Fixture.id());
        assertThat(result).isEmpty();
    }
}
