package com.de.assetmanagement.dto;

import java.time.LocalDateTime;
import com.de.assetmanagement.enums.AssetStatus;

public record AssetResponseDto(

    Long id,
    String name,
    String serialNumber,
    String location,
    AssetStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    String createdBy,
    String updatedBy

) {}