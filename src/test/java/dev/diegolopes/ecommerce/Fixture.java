package dev.diegolopes.ecommerce;


import dev.diegolopes.ecommerce.catalogquery.domain.ItemCondition;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemPicture;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemSeller;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemVariation;
import net.datafaker.Faker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class Fixture {

    private static final Faker FAKER = new Faker();

    public static UUID id() {
        return UUID.randomUUID();
    }

    public static String nickname() {
        return FAKER.random().hex(50).toLowerCase();
    }

    public static String reputationLevel() {
        return FAKER.options().option("SILVER", "GOLD", "PLATINUM");
    }

    public static String title() {
        return FAKER.minecraft().tileItemName();
    }

    public static String description() {
        return FAKER.minecraft().itemName();
    }

    public static BigDecimal price() {
        return BigDecimal.valueOf(FAKER.number().randomDouble(2, 0, 10000));
    }

    public static String currency() {
        return FAKER.money().currencyCode();
    }

    public static ItemCondition condition() {
        return FAKER.options().option(
                ItemCondition.NEW,
                ItemCondition.USED
        );
    }

    public static Map<String, String> attributes() {
        return IntStream.range(0, 5)
                .boxed()
                .collect(Collectors.toMap(
                        i -> FAKER.commerce().productName(),
                        i -> FAKER.commerce().material(),
                        (existing, replacement) -> existing
                ));
    }

    public static Integer quantity() {
        return FAKER.number().randomDigit();
    }

    public static String sku() {
        return FAKER.random().hex(10).toUpperCase();
    }

    public static String gtin() {
        return FAKER.random().hex(10).toUpperCase();
    }

    public static String url() {
        return FAKER.internet().url();
    }

    public static Boolean isThumbnail() {
        return FAKER.random().nextBoolean();
    }

    public static ItemSeller itemSeller() {
        return new ItemSeller(id(), nickname(), reputationLevel());
    }

    public static ItemPicture itemPicture(UUID itemId) {
        return new ItemPicture(id(), itemId, url(), isThumbnail());
    }

    public static ItemVariation itemVariation(UUID itemId) {
        return new ItemVariation(id(), itemId, attributes(), price(), quantity(), sku(), gtin());
    }

    public static ItemDetails itemDetails() {
        var itemId = id();

        List<ItemVariation> variations = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            variations.add(itemVariation(itemId));
        }

        List<ItemPicture> pictures = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            pictures.add(itemPicture(itemId));
        }

        return new ItemDetails(
                itemId,
                itemSeller(),
                title(),
                description(),
                price(),
                currency(),
                condition(),
                variations,
                pictures
        );
    }
}
