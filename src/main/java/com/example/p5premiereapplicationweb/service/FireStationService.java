package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.response.FireStationResponseDTO;
import com.example.p5premiereapplicationweb.model.response.PhoneAlertResponseDTO;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.example.p5premiereapplicationweb.service.SafetyNetService.FIRE_STATIONS;

@Service
public class FireStationService {

    private final FireStationRepository fireStationRepository;

    @Autowired
    public FireStationService(FireStationRepository fireStationRepository) {
        this.fireStationRepository = fireStationRepository;
    }

    public int getFireStationByAddress(String address) {
        for (FireStation fireStation : FIRE_STATIONS) {
            if (fireStation.getAddress().equals(address)) {
                return fireStation.getStation();
            }
        }
        return -1;
    }

    public PhoneAlertResponseDTO getListOfPhoneNumbers(int fireStation) {
        var phoneNumbersList = fireStationRepository.getPhoneNumberWithFireStations(fireStation);

        return new PhoneAlertResponseDTO(phoneNumbersList);
    }
}
