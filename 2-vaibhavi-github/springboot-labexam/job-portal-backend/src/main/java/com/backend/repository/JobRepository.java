package com.backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.Job;
import com.backend.entities.JobType;
import com.backend.entities.CompanyIndustry;

public interface JobRepository extends JpaRepository<Job, Long> {

    // List jobs by location
    List<Job> findByLocation(String location);

    // Delete jobs by type and company name
    int deleteByJobTypeAndCompanyName(JobType jobType, String companyName);

    // Find job by company id and title (for updating salary)
    List<Job> findByCompanyCidAndTitle(Long companyId, String title);

    // List jobs from industry & min salary
    List<Job> findByCompanyIndustryAndSalaryGreaterThanEqual(CompanyIndustry industry, int minSalary);

    // Find job by company name & title (for updating status)
    List<Job> findByCompanyNameAndTitle(String companyName, String title);
}
