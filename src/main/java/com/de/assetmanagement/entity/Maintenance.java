package com.de.assetmanagement.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.de.assetmanagement.enums.MaintenanceType;

@Entity
@Table(name = "MAINTENANCE")
public class Maintenance extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @Column(name = "MAINTENANCE_DATE", nullable = false)
    private LocalDate maintenanceDate;

    @Size(max = 500)
    @Column(length = 500)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ASSET_ID", nullable = false)
    private Asset asset;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "MAINTENANCE_TYPE", nullable = false)
    private MaintenanceType maintenanceType;

    public Maintenance() {
    }

    public Maintenance(
            LocalDate maintenanceDate,
            String description,
            MaintenanceType maintenanceType,
            Asset asset) {

        this.maintenanceDate = maintenanceDate;
        this.description = description;
        this.maintenanceType = maintenanceType;
        this.asset = asset;
    }
    
    public Long getId() {
        return id;
    }

    public LocalDate getMaintenanceDate() {
        return maintenanceDate;
    }
     public void setMaintenanceDate (LocalDate maintenanceDate) {
        this.maintenanceDate = maintenanceDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Asset getAsset() {
        return asset;
    }
     public void setAsset(Asset asset) {
        this.asset = asset;
    }
     
     public MaintenanceType getMaintenanceType() {
    	   return maintenanceType;
    }

    public void setMaintenanceType(
    		MaintenanceType maintenanceType) {
        this.maintenanceType = maintenanceType;
    }
}