package com.softmelon.sofy.service;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.dto.CountryDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Country;

@Repository
public class CountryService extends PublicService<Country, CountryDTO> {

}
