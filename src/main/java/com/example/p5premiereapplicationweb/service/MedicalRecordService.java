package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordService {

    public static List<Person> PERSONS;
    public static List<FireStation> FIRE_STATIONS;
    public static List<MedicalRecord> MEDICAL_RECORDS;

    @Autowired
    public MedicalRecordService(SafetyNetData safetyNetData) {
        if (PERSONS == null || FIRE_STATIONS == null || MEDICAL_RECORDS == null) {
            PERSONS = safetyNetData.getPersons();
            FIRE_STATIONS = safetyNetData.getFireStations();
            MEDICAL_RECORDS = safetyNetData.getMedicalRecords();
        }
    }

    public Optional<Person> getMedicalRecordByName(String firstName, String lastName) {
        Optional<Person> personOptional = PERSONS.stream() //filtre Person par noms et prénoms
                .filter(person -> person.getFirstName().equals(firstName) && person.getLastName().equals(lastName))
                .findFirst();

        if (personOptional.isPresent()) {
            Person person = personOptional.get();

            Optional<MedicalRecord> medicalRecord = MEDICAL_RECORDS.stream() //filtre MR par noms et prénoms
                    .filter(mr -> mr.getFirstName().equals(firstName) && mr.getLastName().equals(lastName))
                    .findFirst();

            medicalRecord.ifPresent(person::setMedicalRecord); //Si même nom et prénom trouvé alors dossier associé à Person
        }
        return personOptional; //retourne person et son MR
    }
}
