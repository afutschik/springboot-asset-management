package com.de.assetmanagement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import com.de.assetmanagement.enums.MaintenanceType;

public record MaintenanceResponseDto(
    Long id,
    LocalDate maintenanceDate,
    String description,
    MaintenanceType maintenanceType,
    Long assetId,
    LocalDateTime createdAt,
    LocalDateTime updatedAt

) {}