package com.softmelon.sofy.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.EductaionDTO;
import com.softmelon.sofy.dto.LanguageDTO;
import com.softmelon.sofy.dto.PersonBelonginListDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.PersonRefereeDetailsDTO;
import com.softmelon.sofy.dto.PersonTypeDTO;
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

	public List<PersonNameResponse> getAllPersonName() {
		return super.findAll().stream().map(person -> new PersonNameResponse(person)).collect(Collectors.toList());
	}

	public PersonDTO findByProjectId(Long id) {
		return super.mapper.toDTO(personRepository.findByProjectsId(id));
	}

	public Integer findNumberOfPeopleOnAProject(Long id) {
		return personRepository.findAllBycandidatedProjectsId(id).size();
	}

	public List<PersonDTO> findAllPeopleOnAProject(Long projectId) {
		return super.mapper.toDTO(personRepository.findAllBycandidatedProjectsId(projectId));
	}

	public List<BelongingListResponse> getBelongingsLists() {
		return personBelonginListService.findAll().stream().map(p -> new BelongingListResponse(p))
				.collect(Collectors.toList());
	}

	public PersonRespone findBYPersonId(Long id) {
		PersonDTO person = super.read(id);
		List<PersonRefereeDetailsDTO> details = detailsService.findDetailsAllPersonId(id);

		if (!details.isEmpty()) {
			return new PersonRespone(person,
					details.stream().map(d -> new PersonRefereeInformationResonse(d)).collect(Collectors.toList()));
		} else {
			return new PersonRespone(person, null);
		}
	}

	public void createPerson(CreatePersonRequest request) {
		PersonDTO person = new PersonDTO();
		List<PersonBelonginListDTO> personBelongings = new ArrayList<>();
		List<PersonRefereeDetailsDTO> personRefereeDetailsToSave = new ArrayList<>();

		List<PersonTypeDTO> type = new ArrayList<>();
		person.setName(request.getName());
		person.setSurname(request.getSurname());
		person.setSex(request.getSex());
		person.setNation(countryService.read(request.getCountryId()));
		person.setDateOfBirth(request.getDateOfBirth());
		person.setPrivateMail(request.getPrivateMail());
		person.setNationality(request.getNationality());
		person.setMail(request.getMail());
		person.setNoTouch(request.getNoTouch());
		person.setTelephoneNumber(request.getTelephoneNumber());
		person.setMunicipality(request.getMunicipality());

		request.getPersonTypeIds().forEach(id -> {
			type.add(personTypeService.read(id));
		});

		person.setProfessionalExperiences(request.getProfessionalExperiences());
		person.setType(type);
		person.setTribute(request.getTribute());
		person.setPrivatePhoneNumber(request.getPrivatePhoneNumber());
		person.setResidenceAddress(request.getResidenceAddress());
		person.setNpa(request.getNpa());
		person.setProfessionalSector(sectorService.read(request.getProfessionalSectorId()));
		request.getBelongingListIds().forEach(id -> {
			personBelongings.add(personBelonginListService.read(id));
		});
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
		request.getEducation().getLanguageIds().forEach(id -> {
			languages.add(languageService.read(id));
		});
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

	public void updatePerson(UpdatePersonRequest request, Long id) {
		PersonDTO person = super.read(id);
		cleanBeforeUpdate(person);
		List<PersonBelonginListDTO> personBelongings = person.getBelongingList();
		List<PersonRefereeDetailsDTO> personRefereeDetailsToSave = new ArrayList<>();
		List<PersonTypeDTO> type = person.getType();

		person.setName(request.getName());
		person.setSurname(request.getSurname());
		person.setSex(request.getSex());
		person.setNation(countryService.read(request.getCountryId()));
		person.setDateOfBirth(request.getDateOfBirth());
		person.setPrivateMail(request.getPrivateMail());
		person.setNationality(request.getNationality());
		person.setMail(request.getMail());
		person.setNoTouch(request.getNoTouch());
		person.setTelephoneNumber(request.getTelephoneNumber());
		person.setMunicipality(request.getMunicipality());
		person.setProfessionalExperiences(request.getProfessionalExperiences());

		request.getPersonTypeIds().forEach(ids -> {
			type.add(personTypeService.read(ids));
		});
		person.setType(type);
		person.setTribute(request.getTribute());
		person.setPrivatePhoneNumber(request.getPrivatePhoneNumber());
		person.setResidenceAddress(request.getResidenceAddress());
		person.setNpa(request.getNpa());
		person.setProfessionalSector(sectorService.read(request.getProfessionalSectorId()));
		request.getBelongingListIds().forEach(ids -> {
			personBelongings.add(personBelonginListService.read(ids));
		});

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
		request.getEducation().getLanguageIds().forEach(ids -> {
			languages.add(languageService.read(ids));
		});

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

	public List<PersonCardsResponse> findAllPeople() {
		return super.findAll().stream().map(person -> new PersonCardsResponse(person)).collect(Collectors.toList());
	}

	public List<ProjectCardsResponse> findProjectsByPersonId(Long id) {
		PersonDTO person = super.read(id);
		return person
				.getProjects().stream().map(p -> new ProjectCardsResponse(p,
						person.getName() + " " + person.getSurname(), findNumberOfPeopleOnAProject(p.getId())))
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

	private int getCurrentYear() {
		Date date = new Date();

		return date.getYear() + 1900;
	}

	private Date changePersonsYear(Date date, int year) throws ParseException {
		// THIS IS THE DAY OF THE BIRTHDAY 		
		String dob = date.toInstant().toString().replace(String.valueOf( year), String.valueOf( getCurrentYear()) ) .split("T")[0];
		
		// TODAYS DATE
		String today = Instant.now().toString().split("T")[0];
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		Date parsedDOB = sdf.parse(dob);
		Date todayParsed = sdf.parse(today);
		
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.DATE, -3);
		
		Date isDay3 = calendar.getTime();
	    
			System.out.println("COMPARING  " +  isDay3 + " to  " + todayParsed);
		long daysBetween = Duration.between(todayParsed.toInstant(),
				isDay3.toInstant()) .toDays();
		System.out.println("DAYS BETWEEN DATES ARE  " + daysBetween);
	    
	    
		return null;
	}

	public List<PersonDTO> getAllAproachingBirthdays()  {

		super.findAll().forEach(person -> {
			if (person.getTribute() && person.getBirthDayReminder()) {
				try {
					changePersonsYear(person.getDateOfBirth(), person.getDateOfBirth().getYear() + 1900);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				/*
				 * long daysBetween = Duration.between(person.getDateOfBirth().toInstant(),
				 * getTodaysDate().toInstant()) .toDays();
				 * System.out.println(person.getDateOfBirth().toInstant() + " - " +
				 * getTodaysDate().toInstant() + " = " + daysBetween);
				 */
			}
		});

		return null;
	}
}