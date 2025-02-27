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
import java.util.stream.Collectors;

@Service
public class SafetyNetService {

    public static List<Person> PERSONS;
    public static List<FireStation> FIRE_STATIONS;
    public static List<MedicalRecord> MEDICAL_RECORDS;

    @Autowired
    public SafetyNetService(SafetyNetData safetyNetData) {
        if (PERSONS == null || FIRE_STATIONS == null || MEDICAL_RECORDS == null) {
            PERSONS = safetyNetData.getPersons();
            FIRE_STATIONS = safetyNetData.getFireStations();
            MEDICAL_RECORDS = safetyNetData.getMedicalRecords();
        }
    }

    public List<Person> getPersonsWithFireStations(int stationNumber) {
        List<String> address = FIRE_STATIONS.stream() //filtre les FS par adresse
                .filter(fs -> fs.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();

        return PERSONS.stream()
                .filter(person -> address.contains(person.getAddress())) //Si les Person contiennent l'adresse souhaité (au dessus) alors Person est sélectionné
                .collect(Collectors.toList());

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

    public int getAge(String firstName, String lastName) {
        Optional<Person> personOptional = getMedicalRecordByName(firstName, lastName);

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

    public int getFireStationByAddress(String address) {
        for (FireStation fireStation : FIRE_STATIONS) {
            if (fireStation.getAddress().equals(address)) {
                return fireStation.getStation();
            }
        }
        return -1;
    }

}
