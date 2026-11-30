package com.de.assetmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.de.assetmanagement.dto.MaintenanceRequestDto;
import com.de.assetmanagement.dto.MaintenanceResponseDto;
import com.de.assetmanagement.entity.Asset;
import com.de.assetmanagement.entity.Maintenance;
import com.de.assetmanagement.exception.ResourceNotFoundException;
import com.de.assetmanagement.repository.MaintenanceRepository;

@Service
public class MaintenanceService {

    private final MaintenanceRepository repository;
    private final AssetService assetService;

    public MaintenanceService(
            MaintenanceRepository repository,
            AssetService assetService) {
        this.repository = repository;
        this.assetService = assetService;
    }

    public List<MaintenanceResponseDto> findByAssetId(Long assetId) {

        assetService.findById(assetId);

        return repository.findByAssetId(assetId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public MaintenanceResponseDto create(
            Long assetId,
            MaintenanceRequestDto request) {

        Asset asset = assetService.findById(assetId);

        Maintenance maintenance =
                new Maintenance(
                        request.maintenanceDate(),
                        request.description(),
                        request.maintenanceType(),
                        asset);
        
        Maintenance saved = repository.save(maintenance);

        return toDto(saved);
    }

    public void delete(Long id) {

        Maintenance maintenance = repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Maintenance with id " + id + " not found"));

        repository.delete(maintenance);
    }

    private MaintenanceResponseDto toDto(
            Maintenance maintenance) {

    	return new MaintenanceResponseDto(
    	        maintenance.getId(),
    	        maintenance.getMaintenanceDate(),
    	        maintenance.getDescription(),
    	        maintenance.getMaintenanceType(),
    	        maintenance.getAsset().getId(),
    	        maintenance.getCreatedAt(),
        		maintenance.getUpdatedAt());   
    }
}