package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
@Service
public class PersonService {

    public static List<Person> PERSONS;
    public static List<FireStation> FIRE_STATIONS;
    public static List<MedicalRecord> MEDICAL_RECORDS;
    private final MedicalRecordService medicalRecordService;

    @Autowired
    public PersonService(SafetyNetData safetyNetData, MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
        if (PERSONS == null || FIRE_STATIONS == null || MEDICAL_RECORDS == null) {
            PERSONS = safetyNetData.getPersons();
            FIRE_STATIONS = safetyNetData.getFireStations();
            MEDICAL_RECORDS = safetyNetData.getMedicalRecords();
        }
    }

    public int getAge(String firstName, String lastName) {
        Optional<Person> personOptional = medicalRecordService.getMedicalRecordByName(firstName, lastName);

        if (personOptional.isEmpty()) { //Si pas de personne correspondant, retour -1
            return -1;
        }

        Person person = personOptional.get();
        MedicalRecord medicalRecord = person.getMedicalRecord(); //récupère le MR associé à person

        if(medicalRecord == null || medicalRecord.getBirthdate() == null) { //Si pas de MR trouvé pour person, alors retourne -1
            return -1;
        }

        DateTimeFormatter formatter  = DateTimeFormatter.ofPattern("MM/dd/yyyy"); //récupère la date en mois/jour/année et la convertis en age
        LocalDate birthdate = LocalDate.parse(medicalRecord.getBirthdate(), formatter);

        return Period.between(birthdate, LocalDate.now()).getYears();
    }

    public List<Person> getPersonsWithAddress(String address) {
        return PERSONS.stream()
                .filter(pAddress -> pAddress.getAddress().equals(address))
                .toList();
    }
}
