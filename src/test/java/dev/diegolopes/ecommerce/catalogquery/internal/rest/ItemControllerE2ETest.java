package dev.diegolopes.ecommerce.catalogquery.internal.rest;

import dev.diegolopes.ecommerce.Fixture;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;
import dev.diegolopes.ecommerce.infrastructure.config.AbstractE2ETest;
import dev.diegolopes.ecommerce.infrastructure.config.TestDataHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.UUID;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ItemControllerE2ETest extends AbstractE2ETest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private TestDataHelper testDataHelper;

    private ItemDetails expectedItemDetails;

    @BeforeEach
    void setUp() {
        expectedItemDetails = Fixture.itemDetails();
        testDataHelper.setUpSeller(expectedItemDetails.seller());
        testDataHelper.setUpItemDetails(expectedItemDetails);
    }

    @AfterEach
    void tearDown() {
        testDataHelper.tearDownSeller(expectedItemDetails.seller().id());
        testDataHelper.tearDownItemDetails(expectedItemDetails.id());
    }

    @Test
    void shouldReturnItemDetailsWhenItemExists() throws Exception {
        mockMvc.perform(get("/v1/catalog/items/{id}", expectedItemDetails.id())
                        .contentType("application/json"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").value(expectedItemDetails.id().toString()))
                .andExpect(jsonPath("$.title").value(expectedItemDetails.title()))
                .andExpect(jsonPath("$.description").value(expectedItemDetails.description()))
                .andExpect(jsonPath("$.basePrice").value(expectedItemDetails.basePrice()))
                .andExpect(jsonPath("$.currency").value(expectedItemDetails.currency()))
                .andExpect(jsonPath("$.condition").value(expectedItemDetails.condition().toString()))
                .andExpect(jsonPath("$.seller").exists())
                .andExpect(jsonPath("$.seller.id").value(expectedItemDetails.seller().id().toString()))
                .andExpect(jsonPath("$.seller.nickname").value(expectedItemDetails.seller().nickname()))
                .andExpect(jsonPath("$.seller.reputationLevel").value(expectedItemDetails.seller().reputationLevel()))
                .andExpect(jsonPath("$.variations").isArray())
                .andExpect(jsonPath("$.variations", hasSize(expectedItemDetails.variations().size())))
                .andExpect(jsonPath("$.variations[0].id").value(expectedItemDetails.variations().getFirst().id().toString()))
                .andExpect(jsonPath("$.variations[0].price").value(expectedItemDetails.variations().getFirst().price()))
                .andExpect(jsonPath("$.variations[0].quantity").value(expectedItemDetails.variations().getFirst().quantity()))
                .andExpect(jsonPath("$.variations[0].sku").value(expectedItemDetails.variations().getFirst().sku()))
                .andExpect(jsonPath("$.variations[0].gtin").value(expectedItemDetails.variations().getFirst().gtin()))
                .andExpect(jsonPath("$.pictures").isArray())
                .andExpect(jsonPath("$.pictures", hasSize(expectedItemDetails.pictures().size())))
                .andExpect(jsonPath("$.pictures[0].id").value(expectedItemDetails.pictures().getFirst().id().toString()))
                .andExpect(jsonPath("$.pictures[0].url").value(expectedItemDetails.pictures().getFirst().url()))
                .andExpect(jsonPath("$.pictures[0].isThumbnail").value(expectedItemDetails.pictures().getFirst().isThumbnail()));
    }

    @Test
    void shouldReturn404WhenItemDoesNotExist() throws Exception {
        UUID nonExistentId = UUID.randomUUID();

        mockMvc.perform(get("/v1/catalog/items/{id}", nonExistentId)
                        .contentType("application/json"))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.title").value("Item Not Found"))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Not found any item with id: " + nonExistentId))
                .andExpect(jsonPath("$.itemId").value(nonExistentId.toString()))
                .andExpect(jsonPath("$.instance").value("/v1/catalog/items/" + nonExistentId));
    }

    @Test
    void shouldReturn400WhenUUIDFormatIsInvalid() throws Exception {
        String invalidUuid = "invalid-uuid-format";

        mockMvc.perform(get("/v1/catalog/items/{id}", invalidUuid)
                        .contentType("application/json"))
                .andDo(print())
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn500WhenIdIsEmpty() throws Exception {
        mockMvc.perform(get("/v1/catalog/items/{id}", "")
                        .contentType("application/json"))
                .andDo(print())
                .andExpect(status().isInternalServerError())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.title").value("Internal Server Error"))
                .andExpect(jsonPath("$.status").value(500));
    }
}
