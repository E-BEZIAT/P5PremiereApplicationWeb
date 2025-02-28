package com.example.p5premiereapplicationweb.service;
import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.model.response.FireStationResponseDTO;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.repository.PersonRepository;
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
    private final FireStationRepository fireStationRepository;

    @Autowired
    public SafetyNetService(SafetyNetData safetyNetData, FireStationRepository fireStationRepository) {
        this.fireStationRepository = fireStationRepository;
        if (PERSONS == null || FIRE_STATIONS == null || MEDICAL_RECORDS == null) {
            PERSONS = safetyNetData.getPersons();
            FIRE_STATIONS = safetyNetData.getFireStations();
            MEDICAL_RECORDS = safetyNetData.getMedicalRecords();
        }
    }

    public List<String> getPhoneNumberWithFireStations(int stationNumber) {
        List<String> addresses = FIRE_STATIONS.stream() //filtre les FS par adresse
                .filter(fs -> fs.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();

        return PERSONS.stream()
                .filter(person -> addresses.contains(person.getAddress()))
                .map(Person::getPhone)//Si les Person contiennent l'adresse souhaité (au dessus) alors Person est sélectionné
                .collect(Collectors.toList());
    }

    public List<Person> getPersonsWithFireStations(int stationNumber) {
        List<String> addresses = FIRE_STATIONS.stream() //filtre les FS par adresse
                .filter(fs -> fs.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();

        return PERSONS.stream()
                .filter(person -> addresses.contains(person.getAddress()))//Si les Person contiennent l'adresse souhaité (au dessus) alors Person est sélectionné
                .collect(Collectors.toList());
    }









    public List<String> getAddressByFireStation(int stationNumber) {
        return FIRE_STATIONS.stream()
                .filter(fsAddress -> fsAddress.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();
        }
}

