package com.example.sercurity.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.sercurity.dto.request.RoleRequest;
import com.example.sercurity.dto.response.RoleResponse;
import com.example.sercurity.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    //bỏ qua permissions ko map.
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
