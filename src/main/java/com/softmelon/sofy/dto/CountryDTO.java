package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AbstractDTO;
import lombok.Data;

@Data
public class CountryDTO extends AbstractDTO {
    private Long id;

    private String code;

    private String name;

}
