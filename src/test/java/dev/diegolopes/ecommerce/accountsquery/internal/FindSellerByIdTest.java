package dev.diegolopes.ecommerce.accountsquery.internal;

import dev.diegolopes.ecommerce.Fixture;
import dev.diegolopes.ecommerce.accountsquery.domain.Seller;
import dev.diegolopes.ecommerce.accountsquery.internal.persistence.seller.SellerQueryEntity;
import dev.diegolopes.ecommerce.accountsquery.internal.persistence.seller.SellerQueryRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Constructor;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindSellerByIdTest {

    @Mock
    private SellerQueryRepository repository;

    @InjectMocks
    private FindSellerByIdImpl service;

    @Test
    @DisplayName("Should return seller when found in repository")
    void shouldReturnSellerWhenFound() throws Exception {
        var expectedSellerId = Fixture.id();
        var expectedSellerNickName= Fixture.nickname();
        var expectedSellerReputationLevel= Fixture.reputationLevel();
        var sellerEntity = createSellerEntity(expectedSellerId, expectedSellerNickName, expectedSellerReputationLevel);
        when(repository.findById(expectedSellerId)).thenReturn(Optional.of(sellerEntity));

        var result = service.execute(expectedSellerId);

        assertThat(result).isPresent();
        assertThat(result.get()).isExactlyInstanceOf(Seller.class);
        assertThat(result.get().id()).isEqualTo(expectedSellerId);
        assertThat(result.get().nickname()).isEqualTo(expectedSellerNickName);
        assertThat(result.get().reputationLevel()).isEqualTo(expectedSellerReputationLevel);
        verify(repository).findById(expectedSellerId);
    }

    @Test
    @DisplayName("Should return empty when seller not found in repository")
    void shouldReturnEmptyWhenSellerNotFound() {
        var expectedSellerId = Fixture.id();
        when(repository.findById(any(UUID.class))).thenReturn(Optional.empty());

        Optional<Seller> result = service.execute(expectedSellerId);

        assertThat(result).isEmpty();
        verify(repository).findById(expectedSellerId);
    }

    private SellerQueryEntity createSellerEntity(UUID id, String nickname, String reputationLevel) throws Exception {
        Constructor<SellerQueryEntity> constructor = SellerQueryEntity.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        SellerQueryEntity entity = constructor.newInstance();

        setField(entity, "id", id);
        setField(entity, "nickname", nickname);
        setField(entity, "reputationLevel", reputationLevel);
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
