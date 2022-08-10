package com.softmelon.sofy.service;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.exceptions.SectorNotFoundException;
import com.softmelon.sofy.exceptions.UserNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.repository.SectorRepository;
import com.softmelon.sofy.repository.UserRepository;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.staticEnum.NumOfEmployeesEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CompanyService extends PublicService<Company, CompanyDTO> {

    @Autowired
    private SectorRepository sectorRepository;

    @Autowired
    private UserRepository userRepository;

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
                        case "uniqueCode": company.setUniqueCode((String) value); break;
                        case "name": company.setName((String) value); break;
                        case "address": company.setAddress((String) value); break;
                        case "webUrl": company.setWebUrl((String) value); break;
                        case "active": company.setActive((Boolean) value); break;
                        case "noTouch": company.setNoTouch((Boolean) value); break;
                        case "phone": company.setPhone((String) value); break;
                        case "notes": company.setNotes((String) value); break;
                        case "email": company.setEmail((String) value); break;
                        case "sector": {
                            var sector = this.sectorRepository.findByName((String) value).
                                    orElseThrow(() -> new SectorNotFoundException("sector"));
                            company.setSector(sector);
                        }
                        break;
                        case "numberOfEmployees": company.setNumberOfEmployees((NumOfEmployeesEnum) value); break;
                        case "aruReferee": {
                            var user = this.userRepository.findByEmail((String) value).
                                    orElseThrow(() -> new UserNotFoundException(
                                            String.format("no user with email: %s found", value)));
                            company.setAruReferee(user);
                        } break;

                        //todo: add more update info
                    }
                }
        );
*/
        return CustomResponseBuilder.build("message", "update successful");
    }
}
