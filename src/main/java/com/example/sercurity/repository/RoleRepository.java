package com.example.sercurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sercurity.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {}
