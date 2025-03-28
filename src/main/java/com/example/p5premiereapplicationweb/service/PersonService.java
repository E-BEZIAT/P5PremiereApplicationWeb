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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    public static List<Person> PERSONS;
    public static List<FireStation> FIRE_STATIONS;
    public static List<MedicalRecord> MEDICAL_RECORDS;
    private final MedicalRecordService medicalRecordService;
    private final PersonRepository personRepository;
    private final FireStationRepository fireStationRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    @Autowired
    public PersonService(SafetyNetData safetyNetData,
                         MedicalRecordService medicalRecordService,
                         PersonRepository personRepository,
                         FireStationRepository fireStationRepository,
                         MedicalRecordRepository medicalRecordRepository)
    {
        this.medicalRecordService = medicalRecordService;
        this.personRepository = personRepository;
        this.fireStationRepository = fireStationRepository;

        if (PERSONS == null || FIRE_STATIONS == null || MEDICAL_RECORDS == null) {
            PERSONS = safetyNetData.getPersons();
            FIRE_STATIONS = safetyNetData.getFireStations();
            MEDICAL_RECORDS = safetyNetData.getMedicalRecords();
        }
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public int getAge(String firstName, String lastName) {
        Optional<MedicalRecord> medicalRecordOptional = medicalRecordRepository.getMedicalRecordByName(
                firstName,
                lastName
        );

        if (medicalRecordOptional.isEmpty() || medicalRecordOptional.get().getBirthdate() == null) { //Si pas de personne correspondant, retour 0
            return 0;
        }

        DateTimeFormatter formatter  = DateTimeFormatter.ofPattern("MM/dd/yyyy"); //récupère la date en mois/jour/année et la convertis en age
        LocalDate birthdate = LocalDate.parse(medicalRecordOptional.get().getBirthdate(), formatter);

        return Period.between(birthdate, LocalDate.now()).getYears();
    }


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

    public FireStationResponseDTO getPeopleByFireStationWithAdultAndChildCount(int stationNumber) {
        var persons = fireStationRepository.getPersonsWithFireStations(stationNumber);
        var countChild = 0;
        var countAdult = 0;

        for (Person person : persons) {

            int age = getAge(person.getFirstName(), person.getLastName()); //Utilise getAge pour récupérer l'age des person
            if (age > 18) { //Si +18 ans alors adulte, sinon enfant
                countAdult++;
            }
            else {
                countChild++;
            }
        }
        return new FireStationResponseDTO(persons, countAdult, countChild);
    }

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

    public CommunityEmailResponseDTO getAllEmailsFromCity(String city) {
        var email = personRepository.getEmailsFromCity(city);

        return new CommunityEmailResponseDTO(email);
    }

    public void addPerson (PersonParameter personParameter) {
        Person existingPerson = personRepository.getPersonsWithFirstNameAndLastName(
                personParameter.getFirstName(),
                personParameter.getLastName()
        );

        if (existingPerson != null) {
            throw new IllegalArgumentException("Cette personne existe déjà.");
        }

        Person person = new Person();
        person.setFirstName(personParameter.getFirstName());
        person.setLastName(personParameter.getLastName());
        person.setPhone(personParameter.getPhone());
        person.setEmail(personParameter.getEmail());
        person.setAddress(personParameter.getAddress());
        person.setCity(personParameter.getCity());
        person.setZip(personParameter.getZip());

        personRepository.savePerson(person);
    }

    public void deletePerson (String firstName, String lastName) {
                personRepository.deletePerson(firstName, lastName);
    }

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
