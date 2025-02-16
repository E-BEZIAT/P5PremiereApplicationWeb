package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.SafetyNetData;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SafetyNetService {

    private final List<Person> persons;
    private final List<FireStation> fireStations;
    private final List<MedicalRecord> medicalRecords;
    private final SafetyNetService safetyNetService;

    public SafetyNetService(List<Person> persons, List<FireStation> fireStations, List<MedicalRecord> medicalRecords, SafetyNetService safetyNetService) {
        this.persons = persons;
        this.fireStations = fireStations;
        this.medicalRecords = medicalRecords;
        this.safetyNetService = safetyNetService;

    }

    public List<Person> getPersonsWithFireStations(int stationNumber) {
        List<String> addresses = fireStations.stream() //filtre les FS par adresse
                .filter(fs -> fs.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();

        return persons.stream()
                .filter(p -> addresses.contains(p.getAddress())) //Si les Person contiennent l'adresse souhaité (au dessus) alors Person est sélectionné
                .collect(Collectors.toList());

    }

    public Optional<Person> getMedicalRecordByName(String firstName, String lastName) {
        Optional<Person> personOptional = persons.stream() //filtre Person par noms et prénoms
                .filter(p -> p.getFirstName().equals(firstName) && p.getLastName().equals(lastName))
                .findFirst();

        if (personOptional.isPresent()) {
            Person person = personOptional.get();

            Optional<MedicalRecord> medicalRecord = medicalRecords.stream() //filtre MR par noms et prénoms
                    .filter(mr -> mr.getFirstName().equals(firstName) && mr.getLastName().equals(lastName))
                    .findFirst();

            medicalRecord.ifPresent(person::setMedicalRecord); //Si même nom et prénom trouvé alors dossier associé à Person
        }
        return personOptional; //retourne person et son MR

    }

    public int getAge(String firstName, String lastName) {
        Optional<Person> personOptional = safetyNetService.getMedicalRecordByName(firstName, lastName);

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
        return birthdate.getYear();

    }


}
