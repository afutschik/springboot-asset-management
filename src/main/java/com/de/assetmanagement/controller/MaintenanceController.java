package com.de.assetmanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.de.assetmanagement.dto.MaintenanceRequestDto;
import com.de.assetmanagement.dto.MaintenanceResponseDto;
import com.de.assetmanagement.service.MaintenanceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/assets/{assetId}/maintenances")
public class MaintenanceController {

    private final MaintenanceService service;

    public MaintenanceController(MaintenanceService service) {
        this.service = service;
    }

    @GetMapping
    public List<MaintenanceResponseDto> getMaintenances(
            @PathVariable Long assetId) {

        return service.findByAssetId(assetId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceResponseDto createMaintenance(
            @PathVariable Long assetId,
            @Valid @RequestBody MaintenanceRequestDto request) {

        return service.create(assetId, request);
    }

    @DeleteMapping("/{maintenanceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMaintenance(
            @PathVariable Long maintenanceId) {

        service.delete(maintenanceId);
    }
}