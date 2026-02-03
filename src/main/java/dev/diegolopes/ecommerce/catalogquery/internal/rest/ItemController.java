package dev.diegolopes.ecommerce.catalogquery.internal.rest;

import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;
import dev.diegolopes.ecommerce.catalogquery.domain.driver.FindItemDetailsById;
import dev.diegolopes.ecommerce.catalogquery.internal.rest.exception.ItemNotFoundException;
import dev.diegolopes.ecommerce.catalogquery.internal.rest.logging.CatalogLogKey;
import io.micrometer.core.annotation.Counted;
import io.micrometer.core.annotation.Timed;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static net.logstash.logback.argument.StructuredArguments.kv;

@RestController
@RequestMapping("/v1/catalog/items")
@Validated
@Tag(name = "Items", description = "API endpoints for querying catalog items")
@Timed(value = "items.get", description = "Time taken to retrieve items")
@Counted(value = "items.get", description = "Number of times items are retrieved")
public class ItemController {

    private static final Logger logger = LoggerFactory.getLogger(ItemController.class);

    private final FindItemDetailsById findItemDetailsById;

    public ItemController(FindItemDetailsById findItemDetailsById) {
        this.findItemDetailsById = findItemDetailsById;
    }

    @Operation(
            summary = "Get item details by ID",
            description = "Retrieves detailed information about a catalog item using its unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Item found successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ItemDetails.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid UUID format",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Item not found",
                    content = @Content
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ItemDetails> getItemById(
            @Parameter(description = "UUID of the item to retrieve", required = true, example = "550e8400-e29b-41d4-a716-446655440000")
            @PathVariable @NotNull @UUID String id
    ) {
        var parsedId = java.util.UUID.fromString(id);

        var itemDetails = findItemDetailsById.execute(parsedId)
                .orElseThrow(() -> new ItemNotFoundException(parsedId));

        logger.info("Item retrieved successfully",
                kv(CatalogLogKey.ITEM_ID, itemDetails.id()),
                kv(CatalogLogKey.SELLER_ID, itemDetails.seller().id())
        );

        return ResponseEntity.ok(itemDetails);
    }
}
