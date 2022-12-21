package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.model.TeamMember;

@Mapper(componentModel = "spring")
public interface TeamMemberMapper extends IMapper<TeamMember, TeamMemberDTO> {

}
