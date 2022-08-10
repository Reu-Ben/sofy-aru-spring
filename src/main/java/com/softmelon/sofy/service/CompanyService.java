package com.softmelon.sofy.service;

import com.softmelon.sofy.mapper.CompanyMapper;
import com.softmelon.sofy.model.Subject;
import com.softmelon.sofy.repository.CompanyRepository;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Company;

import java.util.List;
import java.util.Map;

@Service
public class CompanyService extends PublicService<Company, CompanyDTO> {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private CompanyMapper companyMapper;

    public CompanyDTO create(CreateCompanyRequest request) {

        var company = new CompanyDTO();
        return super.create(company);
    }

    public List<CompanyDTO> getAllCompanies() {
        return super.findAll();
    }

    public CompanyDTO getCompany(Long companyId) {
        return super.read(companyId);
    }

    public Map<Object, Object> updateCompany(Long companyId, Map<String, Object> updateRequest) {
        CompanyDTO companyDTO = super.read(companyId);
        var company = companyMapper.toEntity(companyDTO);
        updateRequest.forEach(
                (change, value) -> {
                    switch (change) {
                        case "subject" -> company.addSubject((Subject) value);
                        //todo: to be re-evaluated
                        case "code" -> company.setCode((String) value);
                        case "phone" -> company.setPhone((String) value);
                        case "email" -> company.setEmail((String) value);
                        case "name" -> company.setName((String) value);
                        case "address" -> company.setAddress((String) value);
                        case "npa" -> company.setNpa((String) value);
                        case "community" -> company.setCommunity((String) value);
                        case "note" -> company.setNote((String) value);
                        case "isActive" -> company.setIsActive((Boolean) value);

                        //todo: add more update info
                    }
                }
        );

        return CustomResponseBuilder.build("message", "update successful");
    }

    public Map<Object, Object> deleteCompany(Long companyId) {
        super.delete(companyId);

        return CustomResponseBuilder.build("message", "company deleted");
    }
 
}
