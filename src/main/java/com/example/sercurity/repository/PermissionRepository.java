package com.example.sercurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sercurity.entity.Permission;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, String> {}
