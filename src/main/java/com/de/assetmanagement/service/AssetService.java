package com.de.assetmanagement.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.de.assetmanagement.dto.AssetRequestDto;
import com.de.assetmanagement.dto.AssetResponseDto;
import com.de.assetmanagement.entity.Asset;
import com.de.assetmanagement.enums.AssetStatus;
import com.de.assetmanagement.exception.ResourceNotFoundException;
import com.de.assetmanagement.repository.AssetRepository;

import static com.de.assetmanagement.specification.AssetSpecifications.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;


@Service
public class AssetService {

    private final AssetRepository repository;

    public AssetService(AssetRepository repository) {
        this.repository = repository;
    }

    public List<AssetResponseDto> findAll() {

        return repository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }
    
    public Asset save(Asset asset) {
        return repository.save(asset);
    }

    public Asset findById(Long id) {

        return repository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException(
                                "Asset with id " + id + " not found"));
    }

    public AssetResponseDto findDtoById(Long id) {

        return toDto(findById(id));
    }

    public AssetResponseDto create(
            AssetRequestDto request) {

        Asset asset = new Asset(
                request.name(),
                request.serialNumber(),
                request.location(),
                request.status());

        Asset saved = repository.save(asset);

        return toDto(saved);
    }
    
    public AssetResponseDto update(
            Long id,
            AssetRequestDto request) {

        Asset asset = findById(id);

        asset.setName(request.name());
        asset.setSerialNumber(request.serialNumber());
        asset.setLocation(request.location());
        asset.setStatus(request.status());

        Asset saved = repository.save(asset);

        return toDto(saved);
    }
    
    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<AssetResponseDto> findByStatus(
            String status) {

        return repository.findByStatus(status)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public List<AssetResponseDto> findByName(
            String name) {

        return repository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public List<AssetResponseDto> findByLocation(
            String location) {

        return repository
                .findByLocationContainingIgnoreCase(location)
                .stream()
                .map(this::toDto)
                .toList();
    }
    
    private AssetResponseDto toDto(Asset asset) {

        return new AssetResponseDto(
                asset.getId(),
                asset.getName(),
                asset.getSerialNumber(),
                asset.getLocation(),
                asset.getStatus(),
                asset.getCreatedAt(),
                asset.getUpdatedAt(),
                asset.getCreatedBy(),
                asset.getUpdatedBy());
    }
    
    public Page<AssetResponseDto> findAll(
            Pageable pageable) {

        return repository.findAll(pageable)
                .map(this::toDto);
    }
    
    public Page<AssetResponseDto> search(
    		AssetStatus status,
            String name,
            String location,
            Pageable pageable) {

        Specification<Asset> spec =
                (root, query, cb) -> cb.conjunction();

        if (status != null) {
            spec = spec.and(hasStatus(status));
        }

        if (name != null && !name.isBlank()) {
            spec = spec.and(hasName(name));
        }

        if (location != null && !location.isBlank()) {
            spec = spec.and(hasLocation(location));
        }

        return repository
                .findAll(spec, pageable)
                .map(this::toDto);
    }
}