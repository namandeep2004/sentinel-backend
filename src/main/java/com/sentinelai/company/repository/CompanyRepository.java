package com.sentinelai.company.repository;
import com.sentinelai.company.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CompanyRepository extends JpaRepository<Company, UUID> {

    List<Company> findByCompanyNameContainingIgnoreCase(String companyName);

    List<Company> findByCountryCode(String countryCode);

    List<Company> findBySectorIgnoreCase(String sector);
}
