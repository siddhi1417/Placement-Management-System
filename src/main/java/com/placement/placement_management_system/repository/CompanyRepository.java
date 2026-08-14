package com.placement.placement_management_system.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.placement.placement_management_system.entity.Company;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    Optional<Company> findByEmail(String email);

    List<Company> findByNameContainingIgnoreCase(String name);

    List<Company> findByIndustryContainingIgnoreCase(String industry);
}