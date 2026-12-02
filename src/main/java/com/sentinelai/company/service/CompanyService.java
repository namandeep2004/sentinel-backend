
package com.sentinelai.company.service;

import com.sentinelai.company.dto.CompanyRequest;
import com.sentinelai.company.dto.CompanyResponse;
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

    // Constructor injection
    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    // 1. Create company
    public CompanyResponse createCompany(CompanyRequest request) {

        Company company = new Company();

        company.setCompanyName(request.getCompanyName());
        company.setLegalName(request.getLegalName());
        company.setDescription(request.getDescription());
        company.setCountryCode(request.getCountryCode());
        company.setSector(request.getSector());
        company.setIndustry(request.getIndustry());
        company.setWebsite(request.getWebsite());

        Company savedCompany = companyRepository.save(company);

        return mapToResponse(savedCompany);
    }

    // 2. Get all companies
    @Transactional(readOnly = true)
    public List<CompanyResponse> getAllCompanies() {

        return companyRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // 3. Get company by ID
    @Transactional(readOnly = true)
    public CompanyResponse getCompanyById(UUID id) {

        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Company not found with ID: " + id));

        return mapToResponse(company);
    }

    // 4. Search companies by name
    @Transactional(readOnly = true)
    public List<CompanyResponse> searchCompanies(String name) {

        return companyRepository
                .findByCompanyNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // 5. Get companies by country
    @Transactional(readOnly = true)
    public List<CompanyResponse> getCompaniesByCountry(
            String countryCode) {

        return companyRepository.findByCountryCode(countryCode)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // 6. Get companies by sector
    @Transactional(readOnly = true)
    public List<CompanyResponse> getCompaniesBySector(String sector) {

        return companyRepository.findBySectorIgnoreCase(sector)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // 7. Update company
    public CompanyResponse updateCompany(
            UUID id, CompanyRequest request) {

        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Company not found with ID: " + id));

        existingCompany.setCompanyName(request.getCompanyName());
        existingCompany.setLegalName(request.getLegalName());
        existingCompany.setDescription(request.getDescription());
        existingCompany.setCountryCode(request.getCountryCode());
        existingCompany.setSector(request.getSector());
        existingCompany.setIndustry(request.getIndustry());
        existingCompany.setWebsite(request.getWebsite());

        Company updatedCompany =
                companyRepository.save(existingCompany);

        return mapToResponse(updatedCompany);
    }

    // 8. Delete company
    public void deleteCompany(UUID id) {

        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Company not found with ID: " + id));

        companyRepository.delete(company);
    }

    // Convert Company entity into CompanyResponse DTO
    private CompanyResponse mapToResponse(Company company) {

        return new CompanyResponse(
                company.getId(),
                company.getCompanyName(),
                company.getLegalName(),
                company.getDescription(),
                company.getCountryCode(),
                company.getSector(),
                company.getIndustry(),
                company.getWebsite(),
                company.getCreatedAt(),
                company.getUpdatedAt()
        );
    }
}
