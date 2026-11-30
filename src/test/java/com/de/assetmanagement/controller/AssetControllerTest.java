package com.de.assetmanagement.controller;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import java.time.LocalDateTime;
import java.util.List;
import com.de.assetmanagement.dto.AssetRequestDto;
import com.de.assetmanagement.dto.AssetResponseDto;
import com.de.assetmanagement.security.JwtService;
import com.de.assetmanagement.service.AssetService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import com.de.assetmanagement.enums.AssetStatus;

@WebMvcTest(
	    controllers = AssetController.class,
	    excludeAutoConfiguration = {
	        SecurityAutoConfiguration.class
	    }
	)
	class AssetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AssetService service;
    
    @MockitoBean
    private JwtService jwtService;
    
    @Test
    void shouldReturnAllAssets() throws Exception {

    	AssetResponseDto asset =
                new AssetResponseDto(
                		1L,
                        "Machine A",
                        "SN001",
                        "Munich",
                        AssetStatus.ACTIVE,
                        LocalDateTime.now(),
                        LocalDateTime.now(),
                        "NameA",
						"NameB");

    	Page<AssetResponseDto> page =
    	        new PageImpl<>(List.of(asset));

    	when(service.findAll(any(Pageable.class)))
    	        .thenReturn(page);

        mockMvc.perform(get("/api/assets"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.content[0].name")
                       .value("Machine A"));
    }
    
    @Test
    void shouldCreateAsset() throws Exception {

        String json = """
            {
                "name":"Machine A",
                "serialNumber":"SN001",
                "location":"Munich",
                "status":"ACTIVE"
            }
            """;

        AssetResponseDto asset =
                new AssetResponseDto(
                		1L,
                        "Machine A",
                        "SN001",
                        "Munich",
                        AssetStatus.ACTIVE,
                        LocalDateTime.now(),
                        LocalDateTime.now(),
                        "NameA",
						"NameB");

        when(service.create(any(AssetRequestDto.class)))
                .thenReturn(asset);

        mockMvc.perform(post("/api/assets")
                .contentType("application/json")
                .content(json))
                .andExpect(status().isCreated());
    }

    @Test
    void shouldReturn400ForInvalidAsset()
            throws Exception {

        String json = """
            {
                "name":"",
                "serialNumber":"",
                "status":null
            }
            """;

        mockMvc.perform(post("/api/assets")
                .contentType("application/json")
                .content(json))
                .andExpect(status().isBadRequest());
    }
    
}