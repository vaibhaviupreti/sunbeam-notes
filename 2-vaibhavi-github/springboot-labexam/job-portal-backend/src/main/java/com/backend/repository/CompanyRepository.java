package com.backend.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.Company;
import com.backend.entities.CompanyIndustry;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    // List all companies by industry and location
    List<Company> findByIndustryAndLocation(CompanyIndustry industry, String location);
}
