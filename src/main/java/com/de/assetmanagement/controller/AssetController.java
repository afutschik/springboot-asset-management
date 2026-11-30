package com.de.assetmanagement.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.de.assetmanagement.service.AssetService;
import com.de.assetmanagement.dto.AssetRequestDto;
import com.de.assetmanagement.dto.AssetResponseDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.RequestParam;
import com.de.assetmanagement.enums.AssetStatus;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/assets")
public class AssetController {

    private final AssetService service;

    public AssetController(AssetService service) {
        this.service = service;
    }

    @GetMapping
    @PreAuthorize(
            "hasAnyRole('USER','ADMIN')")
    public Page<AssetResponseDto> getAllAssets(
    		@ParameterObject Pageable pageable) {

        return service.findAll(pageable);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize(
            "hasAnyRole('USER','ADMIN')")
    public AssetResponseDto getAsset(
            @PathVariable Long id) {

        return service.findDtoById(id);
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize(
            "hasRole('ADMIN')")
    public AssetResponseDto createAsset(
            @Valid @RequestBody AssetRequestDto request) {

        return service.create(request);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize(
            "hasRole('ADMIN')")
    public AssetResponseDto updateAsset(
            @PathVariable Long id,
            @Valid @RequestBody AssetRequestDto request) {

        return service.update(id, request);
    }
    
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize(
            "hasRole('ADMIN')")
    public void deleteAsset(
            @PathVariable Long id) {

        service.delete(id);
    }
    
    @GetMapping("/search")
    public Page<AssetResponseDto> searchAssets(

            @RequestParam(required = false)
            AssetStatus status,

            @RequestParam(required = false)
            String name,

            @RequestParam(required = false)
            String location,

            @ParameterObject
            Pageable pageable) {

        return service.search(
                status,
                name,
                location,
                pageable);
    }
}