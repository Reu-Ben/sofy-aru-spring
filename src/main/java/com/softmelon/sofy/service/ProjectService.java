package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;
import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.dto.ThirdPartyDTO;
import com.softmelon.sofy.exceptions.CandidateExistsException;
import com.softmelon.sofy.exceptions.FileUploadFailedException;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.mapper.InvoiceLinesMapper;
import com.softmelon.sofy.mapper.InvoiceMapper;
import com.softmelon.sofy.mapper.ProjectTimeLineMapper;
import com.softmelon.sofy.model.CandidationStateHistoryDTO;
import com.softmelon.sofy.model.Invoice;
import com.softmelon.sofy.model.InvoiceLines;
import com.softmelon.sofy.model.Project;
import com.softmelon.sofy.repository.InvoiceLinesRepository;
import com.softmelon.sofy.repository.InvoiceRepository;
import com.softmelon.sofy.repository.ProjectRepository;
import com.softmelon.sofy.repository.ProjectTimeLineRepository;
import com.softmelon.sofy.request.CreateProjectRequest;
import com.softmelon.sofy.request.CreateProjectTeamMembersRequest;
import com.softmelon.sofy.response.BusinessLinesChildResponse;
import com.softmelon.sofy.response.InvoiceCalculationResponse;
import com.softmelon.sofy.response.InvoiceLineResponse;
import com.softmelon.sofy.response.InvoiceResponse;
import com.softmelon.sofy.response.ListOfProjectsResponse;
import com.softmelon.sofy.response.PersonNameResponse;
import com.softmelon.sofy.response.ProjectCardsResponse;
import com.softmelon.sofy.response.ProjectCostDetailsResponse;
import com.softmelon.sofy.response.ProjectInvoiceAndLinesResponse;
import com.softmelon.sofy.response.ReadProjectResponse;
import com.softmelon.sofy.service.wrappers.InvoiceDetails;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectStateEnum;

@Service
public class ProjectService extends PublicService<Project, ProjectDTO> {

	@Autowired
	private CompanyService companyService;

	@Autowired
	private CandidationStateHistoryService candidationStateHistoryService;

	@Autowired
	private UserService userService;

	@Autowired
	private PersonService personService;

	@Autowired
	private ThirdPartyService thirdPartyService;

	@Autowired
	private BusinessLineTypeService businessLineTypeService;

	@Autowired
	private ProjectTimeLineRepository projectTimeLineRepository;

	@Autowired
	private CandidatedProjectsService candidatedProjectService;

	@Autowired
	private CandidationStateService candidationStateService;

	@Autowired
	private ProjectTimeLineMapper lineMapper;

	@Autowired
	private InvoiceLinesRepository invoiceLinesService;

	@Autowired
	private InvoiceLinesMapper invoiceLinesMapper;

	@Autowired
	private FileService fileService;

	@Autowired
	private InvoiceRepository invoiceRepository;

	@Autowired
	private InvoiceMapper invoiceMapper;

	@Autowired
	private TeamMemberService teamMemberService;

	@CacheEvict(value = "person-with-projects", allEntries = true)
	public Long createProject(CreateProjectRequest request) {

		if (request.getCompanyId() == null && request.getPersonId() == null) {
			throw new ResourceNotFoundException("Specify the owner");
		}

		if (request.getOwnerType().toString().equals(ProjectOwnerTypeEnum.COMPANY.toString())) {
			CompanyDTO company = companyService.read(request.getCompanyId());
			ProjectDTO project = this.setProjectDetails(request, ProjectOwnerTypeEnum.COMPANY, company.getName());
			company.getProjects().add(project);
			company = companyService.update(company);
			return company.getProjects().get(company.getProjects().size() - 1).getId();

		} else if (request.getOwnerType().toString().equals(ProjectOwnerTypeEnum.PRIVATE.toString())) {
			PersonDTO person = personService.read(request.getPersonId());
			String ownerName = person.getSurname().concat(" ").concat(person.getName());
			ProjectDTO project = setProjectDetails(request, ProjectOwnerTypeEnum.PRIVATE, ownerName);
			project.setOwnerName(person.getName() + " " + person.getSurname());
			person.getProjects().add(project);
			person = personService.update(person);
			return person.getProjects().get(person.getProjects().size() - 1).getId();
		}
		return null;
	}

	@Transactional(propagation = Propagation.REQUIRED)
	// @CacheEvict(value = "person-with-projects", allEntries = true)

	@CacheEvict(value = { "person-with-projects", "person-clients", "person-names", "person-cards",
			"person-cards-v2" }, allEntries = true)
	public void updateProject(CreateProjectRequest request, Long id) {
		if (request.getPersonId() == null && request.getCompanyId() == null) {
			throw new ResourceNotFoundException("Specify the owner");
		}
		ProjectDTO project = super.read(id);
		cleanProjectOwnerBeforeUpdate(project);

		if (request.getOwnerType().toString().equals(ProjectOwnerTypeEnum.COMPANY.toString())) {
			CompanyDTO company = companyService.read(request.getCompanyId());
			project.setOwnerName(company.getName());
			company.getProjects().add(this.updateProjectDetails(request, ProjectOwnerTypeEnum.COMPANY, project));
			companyService.update(company);

		} else if (request.getOwnerType().toString().equals(ProjectOwnerTypeEnum.PRIVATE.toString())) {
			PersonDTO person = personService.read(request.getPersonId());
			String ownerName = person.getSurname() + " " + person.getName();
			project.setOwnerName(ownerName);
			person.getProjects().add(this.updateProjectDetails(request, ProjectOwnerTypeEnum.PRIVATE, project));
			personService.update(person);
		}
	}

	private void cleanProjectOwnerBeforeUpdate(ProjectDTO project) {
		if (project.getOwnerType().toString().equals(ProjectOwnerTypeEnum.COMPANY.toString())) {
			CompanyDTO company = companyService.findByProjectId(project.getId());
			company.getProjects().removeIf(p -> p.getId().equals(project.getId()));
			companyService.update(company);
		} else if (project.getOwnerType().toString().equals(ProjectOwnerTypeEnum.PRIVATE.toString())) {
			PersonDTO person = personService.findByProjectId(project.getId());
			person.getProjects().removeIf(p -> p.getId().equals(project.getId()));
			personService.update(person);
		}
		project.setOwnerType(null);
	}

	private ProjectDTO updateProjectDetails(CreateProjectRequest request, ProjectOwnerTypeEnum owner,
			ProjectDTO project) {

		List<Long> projectReferees = new ArrayList<>();

		project.setMinsBudget(request.getMinsBudget());
		project.setProjectManager(userService.read(request.getProjectManagerId()));
		project.setEndDate(request.getEndDate());
		project.setStartDate(request.getStartDate());
		project.setRate(request.getTariff());
		project.setInvoiceReferee(request.getInvoiceReferee());
		project.setChargeType(request.getChargeType());
		request.getProjectReferees().forEach(id -> {
			projectReferees.add(super.read(id).getId());
		});

		project.setRefereeSex(request.getRefereeSex());
		project.setIsActive(true);
		project.setPredictedInvoiceDate(request.getPredictedInvoiceDate());
		project.setState(ProjectStateEnum.NON_DEFINITO);
		project.setBusinessline(businessLineTypeService.read(request.getBusinessLineId()));
		project.setRefreeProjectIds(projectReferees);
		project.setChargeType(request.getChargeType());
		project.setHoursBudget(request.getHourBudget());
		project.setNotes(request.getNotes());
		project.setOwnerType(owner);
		project.setName(request.getName());
		ProjectDTO saved = super.create(project);

		if (request.getThirdParties() != null) {
			request.getThirdParties().forEach(party -> {
				if (party.getThirdPartyId() == null) {
					ThirdPartyDTO thirdParty = new ThirdPartyDTO();
					thirdParty.setParty(companyService.read(party.getCompanyId()));
					thirdParty.setNotes(party.getNotes());
					thirdParty.setCost(party.getCost());
					thirdParty.setProject(saved);
					thirdPartyService.create(thirdParty);
				} else {
					System.out.println("THIRD PARTY IS ALREADY PRESE£NT");
				}
			});
		}

		teamMemberService.updateProjectTeam(request.getCreateProjectTeamMembersRequestV1s(), saved);

		return saved;
	}

	private ProjectDTO setProjectDetails(CreateProjectRequest request, ProjectOwnerTypeEnum owner, String ownerName) {

		ProjectDTO project = new ProjectDTO();
		List<Long> projectReferees = new ArrayList<>();
		project.setProjectManager(userService.read(request.getProjectManagerId()));
		project.setEndDate(request.getEndDate());
		project.setStartDate(request.getStartDate());
		project.setRate(request.getTariff());
		project.setInvoiceReferee(request.getInvoiceReferee());
		project.setChargeType(request.getChargeType());
		request.getProjectReferees().forEach(id -> {
			projectReferees.add(super.read(id).getId());
		});
		project.setRefereeSex(request.getRefereeSex());
		project.setIsActive(true);
		project.setMinsBudget(request.getMinsBudget());
		project.setPredictedInvoiceDate(request.getPredictedInvoiceDate());
		project.setProjectId(generateProjectName());
		project.setState(ProjectStateEnum.NON_DEFINITO);
		project.setBusinessline(businessLineTypeService.read(request.getBusinessLineId()));
		project.setRefreeProjectIds(projectReferees);
		project.setChargeType(request.getChargeType());
		project.setHoursBudget(request.getHourBudget());
		project.setNotes(request.getNotes());
		project.setOwnerType(owner);
		project.setOwnerName(ownerName);
		project.setName(request.getName());
		ProjectDTO saved = super.create(project);
		if (request.getThirdParties() != null) {
			request.getThirdParties().forEach(party -> {
				ThirdPartyDTO thirdParty = new ThirdPartyDTO();
				thirdParty.setParty(companyService.read(party.getCompanyId()));
				thirdParty.setNotes(Objects.isNull(party.getNotes()) ? " " : party.getNotes());
				thirdParty.setCost(party.getCost());
				thirdParty.setProject(saved);
				thirdPartyService.create(thirdParty);
			});
		}

		String teamMembers;
		if (request.getCreateProjectTeamMembersRequestV1s() != null) {
			teamMembers = teamMemberService.createProjectTeam(request.getCreateProjectTeamMembersRequestV1s(), saved);
			project.setTeamMembers(teamMembers);
		} else {
			teamMembers = teamMemberService.saveCarlotta(saved);
			project.setTeamMembers(teamMembers);
		}

		return saved;

	}

	public List<ListOfProjectsResponse> getListOfprojects() {
		return super.findAll().stream().map(project -> new ListOfProjectsResponse(project))
				.collect(Collectors.toList());
	}

	public List<ListOfProjectsResponse> getCompanyProjects(Long companyId) {
		return companyService.read(companyId).getProjects().stream().filter(p -> p.getIsActive() == true)
				.map(project -> new ListOfProjectsResponse(project)).collect(Collectors.toList());
	}

	public List<ListOfProjectsResponse> getPersonProjectsById(Long personId) {
		return personService.read(personId).getProjects().stream().filter(p -> p.getIsActive() == true)
				.map(project -> new ListOfProjectsResponse(project)).collect(Collectors.toList());
	}

	// @Cacheable(value = "projectCardsCache", key = "#root.methodName")
	public List<ProjectCardsResponse> getProjectCards() {

		List<ProjectCardsResponse> projects = new ArrayList<>();

		List<Long> projectIds = new ArrayList<>();
		List<Long> invoiceIds = new ArrayList<>();

		List<InvoiceDetails> invoiceDetails = new ArrayList<>();

		companyService.findAll().forEach(company -> {
			company.getProjects().forEach(project -> {
				projects.add(new ProjectCardsResponse(project, company.getName(),
						company.getAruReferee().getName() + " " + company.getAruReferee().getSurname(),
						personService.findNumberOfPeopleOnAProject(project.getId()), null));
				projectIds.add(project.getId());
			});
		});

		personService.findAll().forEach(person -> {
			person.getProjects().forEach(project -> {
				projects.add(new ProjectCardsResponse(project, person.getName() + " " + person.getSurname(),
						person.getAruReferee().getName() + " " + person.getAruReferee().getSurname(),
						personService.findNumberOfPeopleOnAProject(project.getId()), null));
				projectIds.add(project.getId());
			});
		});

		List<Invoice> projectInvoice = invoiceRepository.findAllByProjectIdIn(projectIds);
		invoiceIds = projectInvoice.stream().map(i -> i.getId()).collect(Collectors.toList());
		List<InvoiceLines> invoiceLines = invoiceLinesService.findAllByInvoiceIdIn(invoiceIds);

		for (Invoice i : projectInvoice) {
			invoiceDetails.add(new InvoiceDetails(i, filterInvoiceLinesByInvoiceId(i.getId(), invoiceLines)));
		}

		projects.forEach(projectCards -> {
			projectCards.setInvoiceAndLines(invoiceDetails.stream()
					.filter(iDetail -> iDetail.getInvoice().getProject().getId().equals(projectCards.getId()))
					.map(d -> new ProjectInvoiceAndLinesResponse(invoiceMapper.toDTO(d.getInvoice()),
							invoiceLinesMapper.toDTO(d.getLines())))
					.collect(Collectors.toList()));
		});

		return projects.stream().sorted((val, val1) -> val.getProjectId().compareTo(val1.getProjectId()))
				.collect(Collectors.toList());
	}

	private List<InvoiceLines> filterInvoiceLinesByInvoiceId(Long invoiceId, List<InvoiceLines> lines) {
		return lines.stream().filter(line -> line.getInvoice().getId() == invoiceId).collect(Collectors.toList());
	}

	private String getProjectOwnerName(ProjectDTO project) {
		if (project.getOwnerType().toString().equals(ProjectOwnerTypeEnum.COMPANY.toString())) {
			return companyService.findByProjectId(project.getId()).getName();
		} else {
			PersonDTO person = personService.findByProjectId(project.getId());
			return person.getName() + " " + person.getSurname();
		}
	}

	private List<InvoiceLineResponse> mapAllInvoiceLinesByInvoiceId(Long id) {
		List<InvoiceLineResponse> toRet = new ArrayList<>();

		Optional<List<InvoiceLines>> dto = this.invoiceLinesService.findAllByInvoiceId(id);
		if (dto.isPresent()) {
			for (InvoiceLines line : dto.get()) {
				toRet.add(new InvoiceLineResponse(this.invoiceLinesMapper.toDTO(line)));
			}
		}
		return toRet;
	}

	public ReadProjectResponse findByProjectId(Long id) {

		ProjectDTO project = super.read(id);
		List<CandidatedProjectsDTO> candidatedProjects = personService.findAllPeopleOnAProject(id);
		List<ProjectTimeLineDTO> timeLines = findAllProjectTimelinesByProjectId(id).stream()
				.sorted((tLine1, tLine2) -> tLine2.getDate().compareTo(tLine1.getDate())).collect(Collectors.toList());

		List<ThirdPartyDTO> thirdParties = thirdPartyService.findAllByProjectId(id);
		List<ListOfProjectsResponse> relatedProjects = new ArrayList<>();
		project.getRefreeProjectIds().forEach(projectId -> {
			relatedProjects.add(new ListOfProjectsResponse(super.read(projectId)));
		});
		PersonDTO person = null;
		CompanyDTO company = null;
		List<TeamMemberDTO> team = teamMemberService.findAllByProjectId(id).stream()
				.sorted((val, val1) -> val.getMember().getSurname().compareTo(val1.getMember().getSurname()))
				.collect(Collectors.toList());

		List<InvoiceResponse> invoices = this.invoiceRepository.findAllByProjectId(id).stream()
				.map(invoice -> new InvoiceResponse(this.invoiceMapper.toDTO(invoice),
						mapAllInvoiceLinesByInvoiceId(invoice.getId()), null))
				.collect(Collectors.toList());

		if (project.getOwnerType().equals(ProjectOwnerTypeEnum.PRIVATE)) {
			person = personService.findByProjectId(id);
			return new ReadProjectResponse(project, person, thirdParties, relatedProjects, candidatedProjects,
					timeLines, team, invoices);
		} else if (project.getOwnerType().equals(ProjectOwnerTypeEnum.COMPANY)) {
			company = companyService.findByProjectId(id);
			return new ReadProjectResponse(project, company, thirdParties, relatedProjects, candidatedProjects,
					timeLines, team, invoices);
		}
		return null;
	}

	private String generateProjectName() {
		String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR)).split("0")[1];

		return String.format(Locale.getDefault(), year + "-" + "%04d", super.findAll().size() + 1);
	}

	@CacheEvict(value = { "person-with-projects", "person-clients", "person-names", "person-cards",
			"person-cards-v2" }, allEntries = true)
	public void updateProjectState(Long projectId) {
		ProjectDTO project = super.read(projectId);
		if (project.getIsActive()) {
			project.setIsActive(false);
		} else {
			project.setIsActive(true);
		}
		super.update(project);
	}

	public Integer findNumberOfUsersProjects(Long userId) {
		return ((ProjectRepository) repository).findAllByProjectManagerId(userId).size();
	}

	public List<ProjectCardsResponse> getProjectByIsActive(Boolean status) {
		return ((ProjectRepository) repository).findAllByIsActive(status).stream()
				.map(project -> new ProjectCardsResponse(super.mapper.toDTO(project),
						getProjectOwnerName(super.mapper.toDTO(project)),
						personService.findNumberOfPeopleOnAProject(project.getId()), null))
				.collect(Collectors.toList());
	}

	public void createProjectCandidates(Long projectId, CreateProjectTeamMembersRequest request) {

		request.getUserIds().forEach(id -> {

			if (candidatedProjectService.findByProjectIdAndCandidateId(projectId, id) != null) {
				throw new CandidateExistsException(personService.read(id).getName() + "is alrady a candidate!");
			} else {
				CandidatedProjectsDTO cProject = new CandidatedProjectsDTO();
				cProject.setProject(super.read(projectId));
				cProject.setCandidate(personService.read(id));
				cProject.setDate(request.getDate());
				if (request.getStateId() != null) {
					cProject.setState(candidationStateService.read(request.getStateId()));
				}
				cProject = candidatedProjectService.create(cProject);
				CandidationStateHistoryDTO snapshot = new CandidationStateHistoryDTO();
				snapshot.setCandidation(cProject);
				snapshot.setDate(cProject.getDate().toString().substring(0, 10));
				if (cProject.getState() != null) {
					snapshot.setState(cProject.getState().getState());
				}
				candidationStateHistoryService.create(snapshot);
			}

		});
	}

	public List<PersonNameResponse> getProjectCandidates(Long projectId) {
		return personService.findAllPeopleOnAProject(projectId).stream()
				.map(person -> new PersonNameResponse(person.getCandidate())).collect(Collectors.toList());
	}

	public void removeCandidateFromAProject(Long projectId, Long candidateId) {
		CandidatedProjectsDTO candidation = candidatedProjectService.findByProjectIdAndCandidateId(projectId,
				candidateId);
		candidatedProjectService.delete(candidation);
	}

	// @CacheEvict(value = "projectCardsCache", allEntries = true)
	public void deleteProject(Long projectId) {
		ProjectDTO project = super.read(projectId);

		if (project.getOwnerType().toString().equals("COMPANY")) {
			CompanyDTO company = companyService.findByProjectId(projectId);

			company.getProjects().removeIf(p -> p.getId().equals(projectId));

			thirdPartyService.findAllByProjectId(projectId).forEach(party -> {
				thirdPartyService.delete(party);
			});

			companyService.update(company);
		} else if (project.getOwnerType().toString().equals("PRIVATE")) {
			PersonDTO person = personService.findByProjectId(projectId);
			person.getProjects().removeIf(p -> p.getId().equals(projectId));
			thirdPartyService.findAllByProjectId(projectId).forEach(party -> {
				thirdPartyService.delete(party);
			});
			personService.update(person);
		}
		if (project.getProjectFiles() != null) {
			project.getProjectFiles().forEach(f -> {
				fileService.deleteFile(f);
			});
		}
		if (project.getRefreeProjectIds() != null) {
			project.getRefreeProjectIds().clear();
		}
		super.update(project);
		teamMemberService.deleteAllTeamsForUpdate(project);
		super.delete(project);
	}

	public void uploadProjectFiles(List<MultipartFile> files, Long id) throws FileUploadFailedException {
		ProjectDTO project = super.read(id);
		for (MultipartFile file : files) {
			if (file.isEmpty()) {
				throw new FileUploadFailedException("THE CURRENT FILE IS EMPTY");
			}
		}
		project.setProjectFiles(fileService.uploadProjectFiles(files, id));
		super.update(project);
	}

	@Override
	@CacheEvict(value = { "companies" }, allEntries = true)
	public void delete(Long id) {
		CompanyDTO companyDTO = companyService.read(id);
		List<ProjectDTO> projects = companyDTO.getProjects();
		projects.forEach(c -> {
			deleteProject(c.getId());
		});
		companyService.delete(id);
	}

	@CacheEvict(value = { "person-with-projects", "person-clients", "person-names", "person-cards",
			"person-cards-v2" }, allEntries = true)
	public void deletePtojectToPerson(Long id) {
		PersonDTO personDTO = personService.read(id);
		List<ProjectDTO> project = personDTO.getProjects();
		project.forEach(c -> {
			deleteProject(c.getId());
		});
		personService.delete(id);
	}

	public List<ProjectTimeLineDTO> findAllProjectTimelinesByProjectId(Long id) {
		return projectTimeLineRepository.findAllByProjectId(id).stream().map(entity -> lineMapper.toDTO(entity))
				.collect(Collectors.toList());
	}

	public ProjectCostDetailsResponse getProjectCost(Long id) {
		List<InvoiceCalculationResponse> invoiceDetails = new ArrayList<>();

		ProjectDTO dto = super.read(id);
		List<TeamMemberDTO> teams = teamMemberService.findAllByProjectId(id);

		invoiceMapper.toDTO(invoiceRepository.findAllByProjectId(id)).forEach(iV -> {

			Optional<List<InvoiceLines>> lines = invoiceLinesService.findAllByInvoiceId(iV.getId());

			invoiceDetails.add(new InvoiceCalculationResponse(iV,
					lines.isPresent() ? invoiceLinesMapper.toDTO(lines.get()) : null));
		});

		return new ProjectCostDetailsResponse(dto, teams, invoiceDetails);
	}

	public List<BusinessLinesChildResponse> getProjectActivities(Long projectId) {

		ProjectDTO project = super.read(projectId);

		return project.getBusinessline().getBusinessLine().stream().map(p -> new BusinessLinesChildResponse(p))
				.collect(Collectors.toList());

	}

	public void updateTeams() {

		super.findAll().forEach(project -> {
			List<TeamMemberDTO> teamMembers = teamMemberService.findAllByProjectId(project.getId());

			String teams = setTeamDetails(teamMembers);
			System.out.println("\n \n \n TEAMS :" + teams);
			project.setTeamMembers(teams);
			super.update(project);
		});

	}

	private String setTeamDetails(List<TeamMemberDTO> teamMembers) {
		String members = "";
		for (TeamMemberDTO member : teamMembers) {
			members += member.getMember().getInitials() + " ,";
		}

		return members;
	}

}