package com.softmelon.sofy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.TeamMember;
import com.softmelon.sofy.request.CreateProjectTeamMembersRequestV1;

@Service
public class TeamMemberService extends PublicService<TeamMember, TeamMemberDTO> {

	@Autowired
	private UserService userService;

	public void createProjectTeam(List<CreateProjectTeamMembersRequestV1> req, ProjectDTO projectDTO) {
		if (!req.isEmpty()) {
			req.forEach(r -> {
				TeamMemberDTO dto = new TeamMemberDTO();
				dto.setCost(r.getCost());
				dto.setMember(userService.read(r.getUserId()));
				dto.setProject(projectDTO);
				super.create(dto);
			});
		}

	}
}
