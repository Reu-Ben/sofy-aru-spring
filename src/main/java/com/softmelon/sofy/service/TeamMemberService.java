package com.softmelon.sofy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.TeamMember;
import com.softmelon.sofy.repository.TeamMemberRepository;
import com.softmelon.sofy.request.CreateProjectTeamMembersRequestV1;

@Service
public class TeamMemberService extends PublicService<TeamMember, TeamMemberDTO> {

	@Autowired
	private UserService userService;

	private Boolean isCarlottaPresent;

	public void createProjectTeam(List<CreateProjectTeamMembersRequestV1> req, ProjectDTO projectDTO) {

		isCarlottaPresent = false;
		if (!req.isEmpty()) {
			req.forEach(r -> {
				UserDTO teamMember = userService.read(r.getUserId());

				if (teamMember.getEmail().trim().toLowerCase().contains("carlotta.torino@aru-sa.com")) {
					isCarlottaPresent = true;
				}

				TeamMemberDTO dto = new TeamMemberDTO();
				dto.setCost(r.getCost());
				dto.setMember(teamMember);
				dto.setProject(projectDTO);
				super.create(dto);
			});
		}
		if (!isCarlottaPresent) {
			TeamMemberDTO dto = new TeamMemberDTO();
			dto.setCost("0");
			dto.setMember(userService.findByEmail("carlotta.torino@aru-sa.com"));
			dto.setProject(projectDTO);
			super.create(dto);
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
