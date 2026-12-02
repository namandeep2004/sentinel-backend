
package com.sentinelai.company.controller;

import com.sentinelai.company.dto.CompanyRequest;
import com.sentinelai.company.dto.CompanyResponse;
import com.sentinelai.company.service.CompanyService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    // Create a new company
    @PostMapping
    public ResponseEntity<CompanyResponse> createCompany(
            @Valid @RequestBody CompanyRequest request) {

        CompanyResponse savedCompany =
                companyService.createCompany(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedCompany);
    }

    // Get all companies
    @GetMapping
    public ResponseEntity<List<CompanyResponse>> getAllCompanies() {

        return ResponseEntity.ok(
                companyService.getAllCompanies()
        );
    }

    // Get company by ID
    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getCompanyById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                companyService.getCompanyById(id)
        );
    }

    // Search companies by name
    @GetMapping("/search")
    public ResponseEntity<List<CompanyResponse>> searchCompanies(
            @RequestParam String q) {

        return ResponseEntity.ok(
                companyService.searchCompanies(q)
        );
    }

    // Get companies by country
    @GetMapping("/country/{countryCode}")
    public ResponseEntity<List<CompanyResponse>> getCompaniesByCountry(
            @PathVariable String countryCode) {

        return ResponseEntity.ok(
                companyService.getCompaniesByCountry(countryCode)
        );
    }

    // Get companies by sector
    @GetMapping("/sector/{sector}")
    public ResponseEntity<List<CompanyResponse>> getCompaniesBySector(
            @PathVariable String sector) {

        return ResponseEntity.ok(
                companyService.getCompaniesBySector(sector)
        );
    }

    // Update company
    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> updateCompany(
            @PathVariable UUID id,
            @Valid @RequestBody CompanyRequest request) {

        return ResponseEntity.ok(
                companyService.updateCompany(id, request)
        );
    }

    // Delete company
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(
            @PathVariable UUID id) {

        companyService.deleteCompany(id);

        return ResponseEntity.noContent().build();
    }
}
