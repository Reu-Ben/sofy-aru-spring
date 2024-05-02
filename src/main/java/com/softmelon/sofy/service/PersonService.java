package com.softmelon.sofy.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;
import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.EductaionDTO;
import com.softmelon.sofy.dto.LanguageDTO;
import com.softmelon.sofy.dto.PersonBelonginListDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.PersonRefereeDetailsDTO;
import com.softmelon.sofy.dto.PersonTypeDTO;
import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.mapper.CompanyMapper;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.model.Person;
import com.softmelon.sofy.repository.CompanyRepository;
import com.softmelon.sofy.repository.PersonRepository;
import com.softmelon.sofy.request.CreatePersonRequest;
import com.softmelon.sofy.request.CreatePersonTypeRequest;
import com.softmelon.sofy.request.GetPeopleByDateRangeRequest;
import com.softmelon.sofy.response.BelongingListResponse;
import com.softmelon.sofy.response.PersonCardsResponse;
import com.softmelon.sofy.response.PersonCardsResponseV1;
import com.softmelon.sofy.response.PersonNameResponse;
import com.softmelon.sofy.response.PersonRefereeInformationResonse;
import com.softmelon.sofy.response.PersonRespone;
import com.softmelon.sofy.response.ProjectCardsResponse;
import com.softmelon.sofy.response.UpdatePersonRequest;

@Service
public class PersonService extends PublicService<Person, PersonDTO> {

	@Autowired
	private PersonRepository personRepository;

	@Autowired
	private UserService userService;

	@Autowired
	private CompanyRepository companyRepository;

	@Autowired
	private CompanyMapper companyMapper;

	@Autowired
	private CountryService countryService;

	@Autowired
	private PersonTypeService personTypeService;

	@Autowired
	private SectorService sectorService;

	@Autowired
	private LanguageService languageService;

	@Autowired
	private EducationService educationService;

	@Autowired
	private PersonRefereeDetailsService detailsService;

	@Autowired
	private PersonBelonginListService personBelonginListService;

	@Autowired
	private CandidatedProjectsService candidatedProjectsService;

	@Autowired
	private BirthdaySettingsService birthdayService;

	@Cacheable("person-names")
	public List<PersonNameResponse> getAllPersonName() {
		return super.findAll().stream().map(person -> new PersonNameResponse(person))
				.sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname())).collect(Collectors.toList());
	}

	public List<PersonNameResponse> findCandidatesAsPerson() {

		return super.findAll().stream().filter(p -> p.getType().stream().anyMatch(type -> type.getId().equals(1L)))
				.map(person -> new PersonNameResponse(person))
				.sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname())).collect(Collectors.toList());
	}

	@Cacheable("person-clients")
	public List<PersonNameResponse> getAllClients() {
		List<PersonNameResponse> clients = new ArrayList<>();
		for (PersonDTO p : super.findAll()) {
			p.getType().forEach(t -> {
				if (t.getType().equals("CLIENTE")) {
					clients.add(new PersonNameResponse(p));
				}
			});
		}
		return clients.stream().sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname()))
				.collect(Collectors.toList());
	}

	@Cacheable("person-with-projects")
	public List<PersonNameResponse> getAllClientsWithActiveProjects() {

		List<PersonNameResponse> clients = new ArrayList<>();
		for (PersonDTO p : super.findAll()) {
			p.getType().forEach(t -> {
				if (t.getType().equals("CLIENTE") && hasActiveProjects(p)) {
					clients.add(new PersonNameResponse(p));
				}
			});
		}
		return clients.stream().sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname()))
				.collect(Collectors.toList());
	}

	public Boolean hasActiveProjects(PersonDTO person) {
		return person.getProjects().stream().anyMatch(ProjectDTO::getIsActive);

	}

	@Cacheable("person-with-projects-v1")
	public List<PersonNameResponse> getAllClientsProjects() {

		List<PersonNameResponse> clients = new ArrayList<>();
		for (PersonDTO p : super.findAll()) {
			p.getType().forEach(t -> {
				if (t.getType().equals("CLIENTE") && hasProjects(p)) {
					clients.add(new PersonNameResponse(p));
				}
			});
		}
		return clients.stream().sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname()))
				.collect(Collectors.toList());
	}

	public Boolean hasProjects(PersonDTO person) {
		return person.getProjects() != null && !person.getProjects().isEmpty();
	}

	public List<PersonNameResponse> getAll() {
		return super.findAll().stream().map(person -> new PersonNameResponse(person))
				.sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname())).collect(Collectors.toList());

	}

	public PersonDTO findByProjectId(Long id) {
		return super.mapper.toDTO(personRepository.findByProjectsId(id));
	}

	public Integer findNumberOfPeopleOnAProject(Long id) {
		return candidatedProjectsService.findAllByProjectId(id).size();
	}

	public List<CandidatedProjectsDTO> findAllPeopleOnAProject(Long projectId) {
		return candidatedProjectsService.findAllByProjectId(projectId);
	}

	public List<BelongingListResponse> getBelongingsLists() {
		return personBelonginListService.findAll().stream().map(p -> new BelongingListResponse(p))
				.collect(Collectors.toList());
	}

	public PersonRespone findBYPersonId(Long id) {
		PersonDTO person = super.read(id);
		List<PersonRefereeDetailsDTO> details = detailsService.findDetailsAllPersonId(id);
		List<CandidatedProjectsDTO> candidatedProjects = candidatedProjectsService.findAllByCandidateId(id);
		if (!details.isEmpty()) {
			return new PersonRespone(person,
					details.stream().map(d -> new PersonRefereeInformationResonse(d)).collect(Collectors.toList()),
					candidatedProjects);
		} else {
			return new PersonRespone(person, null, candidatedProjects);
		}
	}

	@CacheEvict(value = { "person-with-projects", "person-clients", "person-names", "person-cards",
			"person-cards-v2","person-with-projects-v1" }, allEntries = true)
	public void createPerson(CreatePersonRequest request) {
		PersonDTO person = new PersonDTO();
		List<PersonBelonginListDTO> personBelongings = new ArrayList<>();
		List<PersonRefereeDetailsDTO> personRefereeDetailsToSave = new ArrayList<>();

		List<PersonTypeDTO> type = new ArrayList<>();
		person.setName(request.getName());
		person.setSurname(request.getSurname());
		person.setSex(request.getSex());
		if (request.getCountryId() != null) {
			person.setNation(countryService.read(request.getCountryId()));
		}
		person.setDateOfBirth(request.getDateOfBirth());
		person.setPrivateMail(request.getPrivateMail());
		person.setNationality(request.getNationality());
		person.setMail(request.getMail());
		person.setNoTouch(request.getNoTouch());
		person.setTelephoneNumber(request.getTelephoneNumber());
		person.setMobile(request.getMobile());
		person.setMunicipality(request.getMunicipality());
		person.setGiftAddress(request.getGiftAddress());

		request.getPersonTypeIds().forEach(id -> {
			type.add(personTypeService.read(id));
		});
		if (request.getAruRefereeId() != null) {
			person.setAruReferee(userService.read(request.getAruRefereeId()));
		}
		person.setProfessionalExperiences(request.getProfessionalExperiences());
		person.setType(type);
		person.setTribute(request.getTribute());
		person.setPrivatePhoneNumber(request.getPrivatePhoneNumber());
		person.setResidenceAddress(request.getResidenceAddress());
		person.setNpa(request.getNpa());
		if (request.getProfessionalSectorId() != null) {
			person.setProfessionalSector(sectorService.read(request.getProfessionalSectorId()));
		}
		if (request.getBelongingListIds() != null) {
			request.getBelongingListIds().forEach(id -> {
				personBelongings.add(personBelonginListService.read(id));
			});
		}

		if (request.getRefereeInformation() != null) {
			request.getRefereeInformation().forEach(detail -> {
				PersonRefereeDetailsDTO details = new PersonRefereeDetailsDTO();
				details.setCompany(this.findCompanyById(detail.getCompanyId()));
				details.setDateEnd(detail.getEmploymentEndDate());
				details.setDateStart(detail.getEmploymentDate());
				details.setRole(detail.getRole());
				personRefereeDetailsToSave.add(details);
			});
		}

		person.setBelongingList(personBelongings);
		person.setNotes(request.getNotes());
		person.setBirthDayReminder(request.getBirthDayReminder());
		EductaionDTO education = new EductaionDTO();
		List<LanguageDTO> languages = new ArrayList<>();

		education.setSalary(request.getEducation().getSalary());
		if (request.getEducation().getLanguageIds() != null) {
			request.getEducation().getLanguageIds().forEach(id -> {
				languages.add(languageService.read(id));
			});
		}

		education.setLanguages(languages);
		education.setEducation(request.getEducation().getEducation());
		education.setTechSkills(request.getEducation().getTechSkills());
		person.setEducation(education);
		PersonDTO savedPerson = super.create(person);
		if (!personRefereeDetailsToSave.isEmpty()) {
			personRefereeDetailsToSave.forEach(d -> {
				d.setPerson(savedPerson);
				detailsService.create(d);

			});
		}
	}

	private void cleanBeforeUpdate(PersonDTO person) {
		person.getEducation().getLanguages().clear();
		educationService.update(person.getEducation());
		detailsService.findDetailsAllPersonId(person.getId()).forEach(d -> {
			detailsService.delete(d);
		});
		person.getBelongingList().clear();
		person.getType().clear();
		super.update(person);
	}

	@CacheEvict(value = { "person-with-projects", "person-clients", "person-names", "person-cards",
			"person-cards-v2" , "person-with-projects-v1"}, allEntries = true)
	public void updatePerson(UpdatePersonRequest request, Long id) {

		PersonDTO person = super.read(id);
		cleanBeforeUpdate(person);
		List<PersonBelonginListDTO> personBelongings = person.getBelongingList();
		List<PersonRefereeDetailsDTO> personRefereeDetailsToSave = new ArrayList<>();
		List<PersonTypeDTO> type = person.getType();

		person.setName(request.getName());
		person.setSurname(request.getSurname());
		person.setSex(request.getSex());

		if (request.getCountryId() != null) {
			person.setNation(countryService.read(request.getCountryId()));
		}

		if (request.getAruRefereeId() != null) {
			person.setAruReferee(userService.read(request.getAruRefereeId()));
		}
		person.setDateOfBirth(request.getDateOfBirth());
		person.setPrivateMail(request.getPrivateMail());
		person.setNationality(request.getNationality());
		person.setMail(request.getMail());
		person.setNoTouch(request.getNoTouch());
		person.setTelephoneNumber(request.getTelephoneNumber());
		person.setMobile(request.getMobile());
		person.setMunicipality(request.getMunicipality());
		person.setProfessionalExperiences(request.getProfessionalExperiences());
		person.setGiftAddress(request.getGiftAddress());

		request.getPersonTypeIds().forEach(ids -> {
			type.add(personTypeService.read(ids));
		});
		person.setType(type);
		person.setTribute(request.getTribute());
		person.setPrivatePhoneNumber(request.getPrivatePhoneNumber());
		person.setResidenceAddress(request.getResidenceAddress());
		person.setNpa(request.getNpa());
		if (request.getProfessionalSectorId() != null) {
			person.setProfessionalSector(sectorService.read(request.getProfessionalSectorId()));
		}
		if (request.getBelongingListIds() != null) {
			request.getBelongingListIds().forEach(ids -> {
				personBelongings.add(personBelonginListService.read(ids));
			});
		}

		if (request.getRefereeInformation() != null) {
			request.getRefereeInformation().forEach(detail -> {
				PersonRefereeDetailsDTO details = new PersonRefereeDetailsDTO();
				details.setCompany(this.findCompanyById(detail.getCompanyId()));
				details.setDateEnd(detail.getEmploymentEndDate());
				details.setDateStart(detail.getEmploymentDate());
				details.setRole(detail.getRole());
				personRefereeDetailsToSave.add(details);
			});
		}

		person.setBelongingList(personBelongings);
		person.setNotes(request.getNotes());
		person.setBirthDayReminder(request.getBirthDayReminder());

		EductaionDTO education = person.getEducation();
		List<LanguageDTO> languages = education.getLanguages();

		education.setSalary(request.getEducation().getSalary());
		if (request.getEducation().getLanguageIds() != null) {
			request.getEducation().getLanguageIds().forEach(ids -> {
				languages.add(languageService.read(ids));
			});
		}

		education.setLanguages(languages);
		education.setEducation(request.getEducation().getEducation());
		education.setTechSkills(request.getEducation().getTechSkills());
		person.setEducation(education);
		super.update(person);
		if (!personRefereeDetailsToSave.isEmpty()) {
			personRefereeDetailsToSave.forEach(p -> {
				p.setPerson(person);
				detailsService.create(p);
			});
		}
	}

	@Cacheable("person-cards")
	public List<PersonCardsResponse> findAllPeople() {
		return super.findAll().stream().map(person -> new PersonCardsResponse(person))
				.sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname())).collect(Collectors.toList());
	}

	@Cacheable("person-cards-v2")
	public List<PersonCardsResponseV1> findAllPeopleV1() {
		return super.findAll().stream().map(person -> new PersonCardsResponseV1(person))
				.sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname())).collect(Collectors.toList());
	}

	public List<PersonNameResponse> findAllBirthDayActivePeople() {
		return super.findAll().stream().filter(person -> findAllBirthdayActiveParser(person))
				.map(p -> new PersonNameResponse(p)).collect(Collectors.toList());
	}

	private boolean findAllBirthdayActiveParser(PersonDTO person) {
		if (person.getBirthDayReminder() != null && person.getTribute() != null) {
			return person.getBirthDayReminder() && person.getTribute();
		}
		return false;
	}

	public List<ProjectCardsResponse> findProjectsByPersonId(Long id) {
		PersonDTO person = super.read(id);
		return person
				.getProjects().stream().map(p -> new ProjectCardsResponse(p,
						person.getName() + " " + person.getSurname(), findNumberOfPeopleOnAProject(p.getId()), null))
				.collect(Collectors.toList());
	}

	private CompanyDTO findCompanyById(Long id) {
		if (id == null) {
			return null;
		}
		Optional<Company> company = companyRepository.findById(id);
		if (company.isPresent()) {
			return this.companyMapper.toDTO(company.get());
		} else {
			throw new ResourceNotFoundException("THE COMPANY WITH ID : " + id + " DOES NOT EXIST");
		}
	}

	public List<PersonCardsResponse> findAllByPersonTypeId(Long id) {
		return ((PersonRepository) repository).findAllByTypeId(id).stream()
				.map(person -> new PersonCardsResponse(super.mapper.toDTO(person))).collect(Collectors.toList());
	}

	public List<PersonCardsResponse> findByDateRange(GetPeopleByDateRangeRequest req) {
		List<PersonCardsResponse> people = new ArrayList<>();
		super.findAll().forEach(person -> {
			LocalDate dob = person.getDateOfBirth().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			LocalDate from = req.getFrom().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			LocalDate to = req.getTo().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			if (!dob.isBefore(from) && dob.isBefore(to)) {
				if (person.getTribute()) {
					people.add(new PersonCardsResponse(person));
				}
			}
		});
		return people;
	}

	public List<PersonCardsResponse> findAllByBelongingListId(Long id) {
		return personRepository.findAllByBelongingListId(id).stream()
				.map(person -> new PersonCardsResponse(super.mapper.toDTO(person))).collect(Collectors.toList());
	}

	public void createPersonType(CreatePersonTypeRequest req) {
		PersonTypeDTO personType = new PersonTypeDTO();
		personType.setType(req.getType());
		personTypeService.create(personType);
	}

	public void updatePersonType(CreatePersonTypeRequest req, Long id) {
		PersonTypeDTO personType = personTypeService.read(id);
		personType.setType(req.getType());
		personTypeService.create(personType);
	}

	private int getCurrentYear() {
		return LocalDate.now().getYear();
	}

	private boolean isBirthdayNear(Date date) {
		int currentYear = getCurrentYear();
		LocalDate birthdayThisYear = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
				.withYear(currentYear);
		LocalDate today = LocalDate.now();
		LocalDate birthdayWithAdvance = birthdayThisYear.minusDays(birthdayService.read(1L).getDays());

		return birthdayWithAdvance.isEqual(today);
	}

	public List<PersonDTO> getAllAproachingBirthdays() {
		List<PersonDTO> birthDayCelebrants = new ArrayList<>();
		super.findAll().forEach(person -> {
			Boolean tribue = person.getTribute() != null ? person.getTribute() : false;

			Boolean birthdayReminder = person.getBirthDayReminder() != null ? person.getBirthDayReminder() : false;
			if (tribue && birthdayReminder) {
				if (isBirthdayNear(person.getDateOfBirth())) {
					birthDayCelebrants.add(person);
				}
			}
		});
		return birthDayCelebrants;
	}

	public void updateBirthDayissues() {

		List<Person> people = new ArrayList<>();

		for (Person persone : repository.findAll()) {
			if (persone.getTribute() && persone.getDateOfBirth() != null) {
				people.add(persone);
			}
		}
		super.repository.saveAll(people);
	}
}