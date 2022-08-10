package com.softmelon.sofy.service;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.model.Subject;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CompanyService extends PublicService<Company, CompanyDTO> {

    public CompanyDTO create(CreateCompanyRequest request) {

        var company = new CompanyDTO();
            // todo: use java beans pattern
        return super.create(company);
    }

    public Map<Object, Object> updateCompany(Long companyId, Map<String, Object> updateRequest) {
        CompanyDTO companyDTO = super.read(companyId);

        var company = mapper.toEntity(companyDTO);
/*
        updateRequest.forEach(
                (change, value) -> {
                    switch (change) {
                        case "subject": company.addSubject((Subject) value); break;
                        //todo: to be re-evaluated
                        case "code": company.setCode((String) value); break;
                        case "phone": company.setPhone((String) value); break;
                        case "email": company.setEmail((String) value); break;
                        case "name": company.setName((String) value); break;
                        case "address": company.setAddress((String) value); break;
                        case "npa": company.setNpa((String) value); break;
                        case "community": company.setCommunity((String) value); break;
                        case "note": company.setNote((String) value); break;
                        case "isActive": company.setIsActive((Boolean) value); break;

                        //todo: add more update info
                    }
                }
        );
*/
        return CustomResponseBuilder.build("message", "update successful");
    }
}
