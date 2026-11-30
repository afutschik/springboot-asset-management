package com.de.assetmanagement.specification;

import org.springframework.data.jpa.domain.Specification;
import com.de.assetmanagement.entity.Asset;
import com.de.assetmanagement.enums.AssetStatus;

public final class AssetSpecifications {

    private AssetSpecifications() {
    }

    public static Specification<Asset> hasStatus(
    		AssetStatus status) {

        return (root, query, cb) ->
                cb.equal(
                        root.get("status"),
                        status);
    }

    public static Specification<Asset> hasName(
            String name) {

        return (root, query, cb) ->
                cb.like(
                        cb.upper(root.get("name")),
                        "%" + name.toUpperCase() + "%");
    }

    public static Specification<Asset> hasLocation(
            String location) {

        return (root, query, cb) ->
                cb.like(
                        cb.upper(root.get("location")),
                        "%" + location.toUpperCase() + "%");
    }
}