package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.parameter.FireStationParameter;
import com.example.p5premiereapplicationweb.model.response.PersonInfoDTO;
import com.example.p5premiereapplicationweb.model.response.PersonsByAddressDTO;
import com.example.p5premiereapplicationweb.model.response.PhoneAlertResponseDTO;
import com.example.p5premiereapplicationweb.model.response.StationResponseDTO;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FireStationService {

    private final FireStationRepository fireStationRepository;
    private final PersonRepository personRepository;
    private final PersonService personService;
    private final MedicalRecordService medicalRecordService;

    @Autowired
    public FireStationService(FireStationRepository fireStationRepository, PersonRepository personRepository, PersonService personService, MedicalRecordService medicalRecordService) {
        this.fireStationRepository = fireStationRepository;
        this.personRepository = personRepository;
        this.personService = personService;
        this.medicalRecordService = medicalRecordService;
    }

    public PhoneAlertResponseDTO getListOfPhoneNumbers(int fireStation) {
        var phoneNumbersList = fireStationRepository.getPhoneNumberWithFireStations(fireStation);

        return new PhoneAlertResponseDTO(phoneNumbersList);
    }

    public StationResponseDTO getPersonsByStation(int station) {
        List<String> addresses = fireStationRepository.getAddressByFireStation(List.of(station));

        List<PersonsByAddressDTO> personsByAddress = addresses.stream()
                .map(address -> new PersonsByAddressDTO(address, personService.getListOfResidents(address)))
                .toList();

        return new StationResponseDTO(station, personsByAddress);
    }

    public List<StationResponseDTO> listOfHouseServedByStation(List<Integer> stations) {
        return stations.stream()
                .map(this::getPersonsByStation)
                .toList();
    }

    public void addFireStation(FireStationParameter fireStationParameter) {
        FireStation newFireStation = new FireStation();
        newFireStation.setAddress(fireStationParameter.getAddress());
        newFireStation.setStation(fireStationParameter.getStation());

        fireStationRepository.saveFireStation(newFireStation);
    }

    public void deleteFireStation(String address, int stationNumber) {
                fireStationRepository.deleteFireStation(address, stationNumber);
    }

    public void updateFireStation(FireStationParameter fireStationParameter) {
         FireStation fireStation = fireStationRepository.getFireWithAddress(
                 fireStationParameter.getAddress()
         );

            fireStation.setStation(fireStationParameter.getStation());
    }
}
