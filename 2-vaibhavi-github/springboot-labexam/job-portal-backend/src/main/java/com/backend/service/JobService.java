package com.backend.service;

import java.util.List;

import com.backend.dtos.JobPostDTO;
import com.backend.entities.CompanyIndustry;
import com.backend.entities.Job;
import com.backend.entities.JobType;

public interface JobService {

    // API 2
    Job postJob(JobPostDTO dto);

    // API 3
    List<Job> getJobsByLocation(String location);

    // API 4
    int deleteJobsByTypeAndCompany(
            JobType jobType, String companyName);

    // API 5
    Job updateJobSalary(
            Long companyId, String title, int newSalary);

    // API 6
    List<Job> getJobsByIndustryAndMinSalary(
            CompanyIndustry industry, int minSalary);

    // API 7
    Job markJobUnavailable(
            String companyName, String title);
}
