package com.de.assetmanagement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.de.assetmanagement.enums.MaintenanceType;

public record MaintenanceRequestDto(

	    @NotNull(message = "Maintenance date is required")
	    LocalDate maintenanceDate,

	    @Size(max = 500)
	    String description,

	    @NotNull(message = "Maintenance type is required")
	    MaintenanceType maintenanceType

) {
}