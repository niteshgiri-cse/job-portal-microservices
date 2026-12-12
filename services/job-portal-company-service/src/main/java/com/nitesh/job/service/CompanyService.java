package com.nitesh.job.service;

import com.nitesh.job.domain.CompanyStatus;
import com.nitesh.job.domain.CompanyType;
import com.nitesh.job.domain.IndustryType;
import com.nitesh.job.dto.request.CompanyRequest;
import com.nitesh.job.dto.response.CompanyResponse;
import com.nitesh.job.model.Company;

import java.util.List;

public interface CompanyService {
    CompanyResponse createCompany(Long ownerId, CompanyRequest req) throws Exception;
    CompanyResponse getCompanyById(Long id) throws Exception;
    CompanyResponse updateCompany(Long companyId, Long ownerId, CompanyRequest req) throws Exception;
    CompanyResponse getMyCompany(Long ownerId) throws Exception;
    List<CompanyResponse> getAllCompanies(CompanyType companyType, IndustryType industryType, CompanyStatus companyStatus);

    CompanyResponse verifyCompany(Long companyId) throws Exception;
    void deleteCompany(Long companyId, Long ownerId) throws Exception;
    CompanyResponse deactivateCompany(Long companyId) throws Exception;

    Company getCompanyEntityById(Long id) throws Exception;
}
