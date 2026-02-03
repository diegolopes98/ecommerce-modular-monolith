package dev.diegolopes.ecommerce.catalogquery.internal;

import dev.diegolopes.ecommerce.Fixture;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemDetails;
import dev.diegolopes.ecommerce.catalogquery.domain.ItemSeller;
import dev.diegolopes.ecommerce.catalogquery.domain.driven.FindSellerByIdPort;
import dev.diegolopes.ecommerce.catalogquery.internal.persistence.item.ItemQueryEntity;
import dev.diegolopes.ecommerce.catalogquery.internal.persistence.item.ItemQueryRepository;
import dev.diegolopes.ecommerce.catalogquery.internal.persistence.item.PictureQueryEntity;
import dev.diegolopes.ecommerce.catalogquery.internal.persistence.item.VariationQueryEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Constructor;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindItemDetailsByIdTest {

    @Mock
    private ItemQueryRepository itemQueryRepository;

    @Mock
    private FindSellerByIdPort findSellerByIdPort;

    @InjectMocks
    private FindItemDetailsByIdImpl service;


    @Test
    @DisplayName("Should return ItemDetails when item and seller are found")
    void shouldReturnItemDetailsWhenItemAndSellerFound() throws Exception {
        var itemEntity = createItemEntity();
        var itemId = itemEntity.getId();
        var itemSeller = createItemSeller(itemEntity.getSellerId());
        var sellerId = itemSeller.id();

        when(itemQueryRepository.findById(itemId)).thenReturn(Optional.of(itemEntity));
        when(findSellerByIdPort.findById(sellerId)).thenReturn(Optional.of(itemSeller));

        Optional<ItemDetails> result = service.execute(itemId);

        assertThat(result).isPresent();
        assertThat(result.get()).isInstanceOf(ItemDetails.class);
        assertThat(result.get().id()).isEqualTo(itemId);
        assertThat(result.get().seller()).isEqualTo(itemSeller);
        assertThat(result.get().title()).isEqualTo(itemEntity.getTitle());
        assertThat(result.get().description()).isEqualTo(itemEntity.getDescription());
        assertThat(result.get().basePrice()).isEqualByComparingTo(itemEntity.getBasePrice());
        assertThat(result.get().currency()).isEqualTo(itemEntity.getCurrency());
        assertThat(result.get().condition()).isEqualTo(itemEntity.getCondition());
        assertThat(result.get().variations()).hasSize(5);
        assertThat(result.get().pictures()).hasSize(5);

        verify(itemQueryRepository).findById(itemId);
        verify(findSellerByIdPort).findById(sellerId);
    }

    @Test
    @DisplayName("Should return empty when item found but seller not found by driven port")
    void shouldReturnEmptyWhenItemNotFound() throws Exception{
        var itemEntity = createItemEntity();
        var itemId = itemEntity.getId();
        var sellerId = itemEntity.getSellerId();

        when(itemQueryRepository.findById(itemId)).thenReturn(Optional.of(itemEntity));
        when(findSellerByIdPort.findById(sellerId)).thenReturn(Optional.empty());

        Optional<ItemDetails> result = service.execute(itemId);

        assertThat(result).isEmpty();
        verify(itemQueryRepository).findById(itemId);
        verify(findSellerByIdPort).findById(sellerId);
    }

    @Test
    @DisplayName("Should return empty when item not found but")
    void shouldReturnEmptyWhenSellerNotFound() {
        var itemId = Fixture.id();

        when(itemQueryRepository.findById(itemId)).thenReturn(Optional.empty());

        Optional<ItemDetails> result = service.execute(itemId);

        assertThat(result).isEmpty();
        verify(findSellerByIdPort, never()).findById(any(UUID.class));
    }

    private ItemSeller createItemSeller(UUID sellerId) {
        return new ItemSeller(sellerId, Fixture.nickname(), Fixture.reputationLevel());
    }

    private VariationQueryEntity createVariationEntity(
            UUID itemId
    ) throws Exception {
        Constructor<VariationQueryEntity> constructor = VariationQueryEntity.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        VariationQueryEntity entity = constructor.newInstance();

        setField(entity, "id", Fixture.id());
        setField(entity, "itemId", itemId);
        setField(entity, "attributes", Fixture.attributes());
        setField(entity, "price", Fixture.price());
        setField(entity, "quantity", Fixture.quantity());
        setField(entity, "sku", Fixture.sku());
        setField(entity, "gtin", Fixture.gtin());
        setField(entity, "createdAt", Instant.now());
        setField(entity, "updatedAt", Instant.now());

        return entity;
    }

    private PictureQueryEntity createPictureEntity(
            UUID itemId
    ) throws Exception {
        Constructor<PictureQueryEntity> constructor = PictureQueryEntity.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        PictureQueryEntity entity = constructor.newInstance();

        setField(entity, "id", Fixture.id());
        setField(entity, "itemId", itemId);
        setField(entity, "url", Fixture.url());
        setField(entity, "isThumbnail", Fixture.isThumbnail());
        setField(entity, "createdAt", Instant.now());
        setField(entity, "updatedAt", Instant.now());

        return entity;
    }

    private ItemQueryEntity createItemEntity() throws Exception {
        Constructor<ItemQueryEntity> constructor = ItemQueryEntity.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        ItemQueryEntity entity = constructor.newInstance();

        var itemId = Fixture.id();

        List<VariationQueryEntity> variations = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            variations.add(createVariationEntity(itemId));
        }

        List<PictureQueryEntity> pictures = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            pictures.add(createPictureEntity(itemId));
        }

        setField(entity, "id", itemId);
        setField(entity, "sellerId", Fixture.id());
        setField(entity, "title", Fixture.title());
        setField(entity, "description", Fixture.description());
        setField(entity, "basePrice", Fixture.price());
        setField(entity, "currency", Fixture.currency());
        setField(entity, "condition", Fixture.condition());
        setField(entity, "variations",variations);
        setField(entity, "pictures", pictures);
        setField(entity, "createdAt", Instant.now());
        setField(entity, "updatedAt", Instant.now());

        return entity;
    }

    private void setField(Object target, String fieldName, Object value) throws Exception {
        var field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(target, value);
    }
}
