package com.sentinelai.company.service;

import com.sentinelai.company.entity.Company;
import com.sentinelai.company.repository.CompanyRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    // create company
    public Company createCompany(Company company){
        return companyRepository.save(company);
    }

    // Get all companies
    @Transactional(readOnly = true)
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    // Get company by ID
    @Transactional(readOnly = true)
    public Company getCompanyById(UUID id) {
        return companyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Company not found with ID: " + id));
    }

    // Search companies by name
    @Transactional(readOnly = true)
    public List<Company> searchCompanies(String name) {
        return companyRepository
                .findByCompanyNameContainingIgnoreCase(name);
    }

    // Get companies by country
    @Transactional(readOnly = true)
    public List<Company> getCompaniesByCountry(String countryCode) {
        return companyRepository.findByCountryCode(countryCode);
    }

    // Get companies by sector
    @Transactional(readOnly = true)
    public List<Company> getCompaniesBySector(String sector) {
        return companyRepository.findBySectorIgnoreCase(sector);
    }

    // Delete company
    public void deleteCompany(UUID id) {
        Company company = getCompanyById(id);
        companyRepository.delete(company);
    }

    // Update company
    public Company updateCompany(UUID id, Company updatedCompany) {

        Company existingCompany = getCompanyById(id);

        existingCompany.setCompanyName(updatedCompany.getCompanyName());
        existingCompany.setLegalName(updatedCompany.getLegalName());
        existingCompany.setDescription(updatedCompany.getDescription());
        existingCompany.setCountryCode(updatedCompany.getCountryCode());
        existingCompany.setSector(updatedCompany.getSector());
        existingCompany.setIndustry(updatedCompany.getIndustry());
        existingCompany.setWebsite(updatedCompany.getWebsite());

        return companyRepository.save(existingCompany);
    }

}
