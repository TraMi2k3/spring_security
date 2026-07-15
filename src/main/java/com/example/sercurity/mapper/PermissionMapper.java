package com.example.sercurity.mapper;

import org.mapstruct.Mapper;

import com.example.sercurity.dto.request.PermissionRequest;
import com.example.sercurity.dto.response.PermissionResponse;
import com.example.sercurity.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}