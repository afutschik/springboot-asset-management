package com.de.assetmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.de.assetmanagement.enums.AssetStatus;

public record AssetRequestDto(

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    String name,

    @NotBlank(message = "Serial number is required")
    @Size(max = 50)
    String serialNumber,

    @Size(max = 100)
    String location,

    @NotNull(message = "Status is required")
    AssetStatus status

) {}