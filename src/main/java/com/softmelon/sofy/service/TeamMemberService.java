package com.softmelon.sofy.service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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

	public String createProjectTeam(List<CreateProjectTeamMembersRequestV1> req, ProjectDTO projectDTO) {
		boolean isCarlottaPresent = req.stream().anyMatch(
				r -> userService.read(r.getUserId()).getEmail().trim().equalsIgnoreCase("carlotta.torino@aru-sa.com"));

		String teamMembers = "";
		req.forEach(r -> {
			UserDTO teamMember = userService.read(r.getUserId());
			TeamMemberDTO dto = new TeamMemberDTO();
			String cost = Objects.isNull(r.getCost()) ? "0.00" : r.getCost();
			teamMembers.concat(teamMember.getInitials()).concat(",");
			dto.setCost(cost);
			dto.setMember(teamMember);
			dto.setProject(projectDTO);
			super.create(dto);
		});

		if (!isCarlottaPresent) {
			return saveCarlotta(projectDTO);
		}
		return teamMembers;
	}

	public String saveCarlotta(ProjectDTO project) {
		UserDTO carlottaUser = userService.findByEmail("carlotta.torino@aru-sa.com");

		TeamMemberDTO dto = new TeamMemberDTO();
		dto.setCost("0.00");
		dto.setMember(carlottaUser);
		dto.setProject(project);
		super.create(dto);
		return carlottaUser.getInitials();
	}

	public void deleteAllTeamsForUpdate(ProjectDTO pDTO) {
		List<TeamMember> teamMembers = ((TeamMemberRepository) repository).findAllByProjectId(pDTO.getId());
		List<Long> ids = teamMembers.stream().map(t -> t.getId()).collect(Collectors.toList());
		teamMembers.forEach(t -> {
			t.setProject(null);
			t.setMember(null);
		});
		super.repository.saveAll(teamMembers);
		ids.forEach(id -> {
			super.delete(id);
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

	public List<TeamMemberDTO> findAllByProjectIds(List<Long> id) {
		return super.mapper.toDTO(((TeamMemberRepository) repository).findAllByProjectIdIn(id));
	}

	public TeamMemberDTO findByMemberIdAndProjectId(Long memberId, Long projectId) {
		return super.mapper.toDTO(((TeamMemberRepository) repository).findByMemberIdAndProjectId(memberId, projectId));
	}

}
