
package com.sentinelai.company.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class CompanyResponse {

    private UUID id;
    private String companyName;
    private String legalName;
    private String description;
    private String countryCode;
    private String sector;
    private String industry;
    private String website;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CompanyResponse() {
    }

    public CompanyResponse(
            UUID id,
            String companyName,
            String legalName,
            String description,
            String countryCode,
            String sector,
            String industry,
            String website,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {

        this.id = id;
        this.companyName = companyName;
        this.legalName = legalName;
        this.description = description;
        this.countryCode = countryCode;
        this.sector = sector;
        this.industry = industry;
        this.website = website;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getLegalName() {
        return legalName;
    }

    public String getDescription() {
        return description;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getSector() {
        return sector;
    }

    public String getIndustry() {
        return industry;
    }

    public String getWebsite() {
        return website;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
