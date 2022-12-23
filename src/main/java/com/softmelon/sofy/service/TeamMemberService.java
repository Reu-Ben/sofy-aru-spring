package com.softmelon.sofy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.TeamMember;
import com.softmelon.sofy.repository.TeamMemberRepository;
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

	private void deleteAllTeamsForUpdate(ProjectDTO pDTO) {
		List<TeamMember> teamMembers = ((TeamMemberRepository) repository).findAllByProjectId(pDTO.getId());
		teamMembers.forEach(t -> {
			super.delete(t.getId());
		});

	}

	public void updateProjectTeam(List<CreateProjectTeamMembersRequestV1> req, ProjectDTO projectDTO) {

		this.deleteAllTeamsForUpdate(projectDTO);

		if (req != null) {
			this.createProjectTeam(req, projectDTO);
		}
	}

	public List<TeamMemberDTO> findAllByProjectId(Long id) {
		return super.mapper.toDTO(((TeamMemberRepository) repository).findAllByProjectId(id));
	}

	public TeamMemberDTO findByMemberIdAndProjectId(Long memberId, Long projectId) {
		return super.mapper.toDTO(((TeamMemberRepository) repository).findByMemberIdAndProjectId(memberId, projectId));
	}

}
