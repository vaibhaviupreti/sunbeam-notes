package com.backend.service;

import java.util.List;

import com.backend.entities.Company;
import com.backend.entities.CompanyIndustry;

public interface CompanyService {

    // API 1
    List<Company> getCompaniesByIndustryAndLocation(
            CompanyIndustry industry, String location);
}
