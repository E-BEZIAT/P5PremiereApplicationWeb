package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.model.parameter.PersonParameter;
import com.example.p5premiereapplicationweb.model.response.*;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.repository.MedicalRecordRepository;
import com.example.p5premiereapplicationweb.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    public static List<Person> PERSONS;
    public static List<FireStation> FIRE_STATIONS;
    public static List<MedicalRecord> MEDICAL_RECORDS;
    private final PersonRepository personRepository;
    private final FireStationRepository fireStationRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    @Autowired
    public PersonService(SafetyNetData safetyNetData,
                         PersonRepository personRepository,
                         FireStationRepository fireStationRepository,
                         MedicalRecordRepository medicalRecordRepository)
    {
        this.personRepository = personRepository;
        this.fireStationRepository = fireStationRepository;

        if (PERSONS == null || FIRE_STATIONS == null || MEDICAL_RECORDS == null) {
            PERSONS = safetyNetData.getPersons();
            FIRE_STATIONS = safetyNetData.getFireStations();
            MEDICAL_RECORDS = safetyNetData.getMedicalRecords();
        }
        this.medicalRecordRepository = medicalRecordRepository;
    }

    /**
     * Compare the birthdate and the local date to get the age of a Person
     * @param firstName
     * @param lastName
     * @return
     */
    public int getAge(String firstName, String lastName) {
        Optional<MedicalRecord> medicalRecordOptional = medicalRecordRepository.getMedicalRecordByName(
                firstName,
                lastName
        );
        if (medicalRecordOptional.isEmpty() || medicalRecordOptional.get().getBirthdate() == null) {
            return 0;
        }
        DateTimeFormatter formatter  = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate birthdate = LocalDate.parse(medicalRecordOptional.get().getBirthdate(), formatter);

        return Period.between(birthdate, LocalDate.now()).getYears();
    }

    /**
     * Return the persons who lived at an address
     * @param address
     * @return
     */
    public List<FireResponseDTO> getPersonsAndInformationsForAddress(String address) {
        List<Person> persons = personRepository.getPersonsWithAddress(address);

        return persons.stream()
                .map(person -> {
                    int age = getAge(person.getFirstName(), person.getLastName());
                    int fireStationNumber = fireStationRepository.getFireStationByAddress(address);
                    Optional<MedicalRecord> medicalRecord = medicalRecordRepository.getMedicalRecordByName(
                            person.getFirstName(),
                            person.getLastName()
                    );
                    return new FireResponseDTO(
                            person.getFirstName(),
                            person.getLastName(),
                            person.getPhone(),
                            age,
                            fireStationNumber,
                            medicalRecord.orElse(null));
                })
                .toList();
    }

    /**
     * Return a list of persons served by one firestation and the count of adult and child
     * @param stationNumber
     * @return
     */
    public FireStationResponseDTO getPeopleByFireStationWithAdultAndChildCount(int stationNumber) {
        var persons = fireStationRepository.getPersonsWithFireStations(stationNumber);
        var countChild = 0;
        var countAdult = 0;

        for (Person person : persons) {
            int age = getAge(person.getFirstName(), person.getLastName());
            if (age > 18) {
                countAdult++;
            }
            else {
                countChild++;
            }
        }
        return new FireStationResponseDTO(persons, countAdult, countChild);
    }

    /**
     * Return a list of child at an address and a list of the others residents
     * If there is not a child at address, return an empty list
     * @param address
     * @return
     */
    public List<ChildAlertResponseDTO> getListOfChildAlerts(String address) {

        List<Person> persons = personRepository.getPersonsWithAddress(address);
        List<Person> children = persons.stream()
                .filter(p -> getAge(p.getFirstName(), p.getLastName()) < 18)
                .toList();
        List<Person> otherPersons = persons.stream()
                .filter(p -> getAge(p.getFirstName(), p.getLastName()) > 18)
                .toList();

        if(children.isEmpty()) {
            return Collections.emptyList();
        }

        return children.stream()
                .map(child -> new ChildAlertResponseDTO(
                            child.getFirstName(),
                            child.getLastName(),
                            getAge(child.getFirstName(), child.getLastName()),
                            otherPersons))
                .toList();
    }

    /**
     * Return informations from a person
     * @param lastName
     * @return
     */
    public List<PersonInfoLastNameResponseDTO> getListOfInfoFromLastName(String lastName) {
        List<Person> persons = personRepository.getPersonsWithLastName(lastName);
        return persons.stream()
                .map(person -> {
                    int age = getAge(person.getFirstName(), person.getLastName());
                    Optional<MedicalRecord> medicalRecord = medicalRecordRepository.getMedicalRecordByName(
                            person.getFirstName(),
                            person.getLastName()
                    );
                    return new PersonInfoLastNameResponseDTO(
                            person.getLastName(),
                            person.getAddress(),
                            age,
                            person.getEmail(),
                            medicalRecord.orElse(null));
                })
                .toList();
    }

    /**
     * Return a list of email from residents of a city
     * @param city
     * @return
     */
    public CommunityEmailResponseDTO getAllEmailsFromCity(String city) {
        var email = personRepository.getEmailsFromCity(city);

        return new CommunityEmailResponseDTO(email);
    }

    /**
     * Save a Person in a list
     * @param personParameter
     */
    public void addPerson (PersonParameter personParameter) {
        Person existingPerson = personRepository.getPersonsWithFirstNameAndLastName(
                personParameter.getFirstName(),
                personParameter.getLastName()
        );
        if (existingPerson != null) {
            throw new IllegalArgumentException("Cette personne existe déjà.");
        }
        Person person = new Person(
                personParameter.getFirstName(),
                personParameter.getLastName(),
                personParameter.getAddress(),
                personParameter.getCity(),
                personParameter.getZip(),
                personParameter.getPhone(),
                personParameter.getEmail()
                );
        personRepository.savePerson(person);
    }

    /**
     * Delete a Person from a list
     * @param firstName
     * @param lastName
     */
    public void deletePerson (String firstName, String lastName) {
                personRepository.deletePerson(firstName, lastName);
    }

    /**
     * Update a Person from a list
     * @param personParameter
     */
    public void updatePerson (PersonParameter personParameter) {
        Person person = personRepository.getPersonsWithFirstNameAndLastName(
                personParameter.getFirstName(),
                personParameter.getLastName()
        );
        person.setPhone(personParameter.getPhone());
        person.setEmail(personParameter.getEmail());
        person.setAddress(personParameter.getAddress());
        person.setCity(personParameter.getCity());
        person.setZip(personParameter.getZip());
    }

    /**
     * Return a list of residents of an address
     * @param address
     * @return
     */
    public List<PersonInfoDTO> getListOfResidents (String address) {
        List<Person> residents = personRepository.getPersonsWithAddress(address);
        return residents.stream()
                .map(person -> {
                    int age = getAge(person.getFirstName(), person.getLastName());
                    Optional<MedicalRecord> medicalRecord = medicalRecordRepository.getMedicalRecordByName(
                            person.getFirstName(),
                            person.getLastName()
                    );
                    return new PersonInfoDTO(
                            person.getFirstName(),
                            person.getLastName(),
                            person.getPhone(),
                            age,
                            medicalRecord.orElse(null));
                })
                .toList();
    }
}
