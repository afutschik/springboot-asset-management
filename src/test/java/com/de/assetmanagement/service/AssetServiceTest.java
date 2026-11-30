package com.de.assetmanagement.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import com.de.assetmanagement.exception.ResourceNotFoundException;
import com.de.assetmanagement.repository.AssetRepository;
import com.de.assetmanagement.dto.AssetResponseDto;
import com.de.assetmanagement.entity.Asset;
import com.de.assetmanagement.enums.AssetStatus;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AssetServiceTest {

    @Mock
    private AssetRepository repository;

    @InjectMocks
    private AssetService service;

    @Test
    void shouldReturnAllAssets() {

        Asset asset = new Asset(
                "Machine A",
                "SN001",
                "Munich",
                AssetStatus.ACTIVE);

        when(repository.findAll())
                .thenReturn(List.of(asset));

        List<AssetResponseDto> result = service.findAll();

        assertEquals(1, result.size());
        assertEquals("Machine A", result.get(0).name());

        verify(repository).findAll();
    }

    @Test
    void shouldFindAssetById() {

        Asset asset = new Asset(
                "Machine A",
                "SN001",
                "Munich",
                AssetStatus.ACTIVE);

        when(repository.findById(1L))
                .thenReturn(Optional.of(asset));

        Asset result = service.findById(1L);

        assertEquals("Machine A", result.getName());
    }

    @Test
    void shouldThrowExceptionWhenAssetNotFound() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.findById(99L));
    }

    @Test
    void shouldSaveAsset() {

        Asset asset = new Asset(
                "Machine A",
                "SN001",
                "Munich",
                AssetStatus.ACTIVE);

        when(repository.save(asset))
                .thenReturn(asset);

        Asset result = service.save(asset);

        assertEquals("Machine A", result.getName());

        verify(repository).save(asset);
    }
}