package com.placement.placement_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.placement.placement_management_system.entity.Company;
import com.placement.placement_management_system.exception.ResourceNotFoundException;
import com.placement.placement_management_system.repository.CompanyRepository;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Company getCompanyById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Company not found with ID: " + id));
    }

    public Company createCompany(Company company) {

        if (companyRepository.findByEmail(company.getEmail()).isPresent()) {
            throw new RuntimeException(
                "Company with this email already exists");
        }

        return companyRepository.save(company);
    }

    public Company updateCompany(Long id, Company updatedCompany) {

        Company existingCompany = getCompanyById(id);

        existingCompany.setName(updatedCompany.getName());
        existingCompany.setEmail(updatedCompany.getEmail());
        existingCompany.setPhone(updatedCompany.getPhone());
        existingCompany.setLocation(updatedCompany.getLocation());
        existingCompany.setIndustry(updatedCompany.getIndustry());

        return companyRepository.save(existingCompany);
    }

    public void deleteCompany(Long id) {

        Company company = getCompanyById(id);

        companyRepository.delete(company);
    }

    public List<Company> searchByName(String name) {
        return companyRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Company> searchByIndustry(String industry) {
        return companyRepository.findByIndustryContainingIgnoreCase(industry);
    }
}