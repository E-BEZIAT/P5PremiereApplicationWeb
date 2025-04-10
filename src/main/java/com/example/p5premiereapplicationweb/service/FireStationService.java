package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.parameter.FireStationParameter;
import com.example.p5premiereapplicationweb.model.response.PersonsByAddressDTO;
import com.example.p5premiereapplicationweb.model.response.PhoneAlertResponseDTO;
import com.example.p5premiereapplicationweb.model.response.StationResponseDTO;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FireStationService {

    private final FireStationRepository fireStationRepository;
    private final PersonService personService;

    @Autowired
    public FireStationService(FireStationRepository fireStationRepository,
                              PersonService personService
    ) {
        this.fireStationRepository = fireStationRepository;
        this.personService = personService;
    }

    /**
     * Return a list of phone numbers
     * @param fireStation
     * @return
     */
    public PhoneAlertResponseDTO getListOfPhoneNumbers(int fireStation) {
        var phoneNumbersList = fireStationRepository.getPhoneNumberWithFireStations(fireStation);

        return new PhoneAlertResponseDTO(phoneNumbersList);
    }

    /**
     * Return a list of Persons served by stations
     * @param station
     * @return
     */
    public StationResponseDTO getPersonsByStation(int station) {
        List<String> addresses = fireStationRepository.getAddressByFireStation(List.of(station));

        List<PersonsByAddressDTO> personsByAddress = addresses.stream()
                .map(address -> new PersonsByAddressDTO(address, personService.getListOfResidents(address)))
                .toList();

        return new StationResponseDTO(station, personsByAddress);
    }

    /**
     * Return a list of Persons living at an address
     * @param stations
     * @return
     */
    public List<StationResponseDTO> listOfHouseServedByStation(List<Integer> stations) {
        return stations.stream()
                .map(this::getPersonsByStation)
                .toList();
    }

    /**
     * Save a new FireStation in the list
     * @param fireStationParameter
     */
    public void addFireStation(FireStationParameter fireStationParameter) {
        FireStation newFireStation = new FireStation(
                fireStationParameter.getAddress(),
                fireStationParameter.getStation()
        );
        fireStationRepository.saveFireStation(newFireStation);
    }

    /**
     * Delete a FireStation from the list
     * @param address
     * @param stationNumber
     */
    public void deleteFireStation(String address, int stationNumber) {
                fireStationRepository.deleteFireStation(address, stationNumber);
    }

    /**
     * Update a FireStation from the list
     * @param fireStationParameter
     */
    public void updateFireStation(FireStationParameter fireStationParameter) {
         FireStation fireStation = fireStationRepository.getFireWithAddress(
                 fireStationParameter.getAddress()
         );
         fireStation.setStation(fireStationParameter.getStation());
    }
}
