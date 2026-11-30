package com.de.assetmanagement.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.de.assetmanagement.entity.Asset;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AssetRepository
	extends JpaRepository<Asset, Long>,
		JpaSpecificationExecutor<Asset> {

    List<Asset> findByStatus(String status);

    List<Asset> findByLocationContainingIgnoreCase(
    		String location);
    
    List<Asset> findByNameContainingIgnoreCase(
    		String name);
}