package com.sentinelai.company.controller;

import com.sentinelai.company.entity.Company;
import com.sentinelai.company.service.CompanyService;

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

    //create company
    @PostMapping
    public ResponseEntity<Company> createCompany(@RequestBody Company company){
        Company savedCompany = companyService.createCompany(company);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedCompany);
    }

    // 2. Get all companies
    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {

        List<Company> companies = companyService.getAllCompanies();

        return ResponseEntity.ok(companies);
    }
    // 3. Get company by ID
    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(
            @PathVariable UUID id) {

        Company company = companyService.getCompanyById(id);

        return ResponseEntity.ok(company);
    }

    // 4. Search companies by name
    @GetMapping("/search")
    public ResponseEntity<List<Company>> searchCompanies(
            @RequestParam String q) {

        List<Company> companies = companyService.searchCompanies(q);

        return ResponseEntity.ok(companies);
    }

    // 5. Get companies by country
    @GetMapping("/country/{countryCode}")
    public ResponseEntity<List<Company>> getCompaniesByCountry(
            @PathVariable String countryCode) {

        List<Company> companies =
                companyService.getCompaniesByCountry(countryCode);

        return ResponseEntity.ok(companies);
    }

    // 6. Get companies by sector
    @GetMapping("/sector/{sector}")
    public ResponseEntity<List<Company>> getCompaniesBySector(
            @PathVariable String sector) {

        List<Company> companies =
                companyService.getCompaniesBySector(sector);

        return ResponseEntity.ok(companies);
    }

    // 7. Update a company
    @PutMapping("/{id}")
    public ResponseEntity<Company> updateCompany(
            @PathVariable UUID id,
            @RequestBody Company company) {

        Company updatedCompany =
                companyService.updateCompany(id, company);

        return ResponseEntity.ok(updatedCompany);
    }

    // 8. Delete a company
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(
            @PathVariable UUID id) {

        companyService.deleteCompany(id);

        return ResponseEntity.noContent().build();
    }
}
