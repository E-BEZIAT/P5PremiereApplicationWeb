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

    public List<StationResponseDTO> listOfHouseServedByStation(List<Integer> stations) {
        return stations.stream()
                .map(station -> {
                    List<String> addresses = fireStationRepository.getAddressByFireStation(List.of(station));

                    List<PersonsByAddressDTO> personsByAddress = addresses.stream()
                            .map(address -> {
                                List<Person> persons = personRepository.getPersonsWithAddress(address);

                                List<PersonInfoDTO> residents = persons.stream()
                                        .map(person -> {
                                            int age = personService.getAge(person.getFirstName(), person.getLastName());
                                            Optional<MedicalRecord> medicalRecord = medicalRecordService.getMedicalRecordByName(person.getFirstName(), person.getLastName());

                                            return new PersonInfoDTO(
                                                    person.getFirstName(),
                                                    person.getLastName(),
                                                    person.getPhone(),
                                                    age,
                                                    medicalRecord.orElse(null));
                                        })
                                        .toList();
                                return new PersonsByAddressDTO(address, residents);
                            })
                            .toList();

                    return new StationResponseDTO(station, personsByAddress);
                })
                .toList();
    }

    public void addFireStation(FireStationParameter fireStationParameter) {
        FireStation newFireStation = new FireStation();
        newFireStation.setAddress(fireStationParameter.getAddress());
        newFireStation.setStation(fireStationParameter.getStation());

        fireStationRepository.saveFireStation(newFireStation);
    }

    public void deleteFireStation(FireStationParameter fireStationParameter) {
                fireStationRepository.deleteFireStation(fireStationParameter.getAddress(), fireStationParameter.getStation());
    }

    public void updateFireStation(FireStationParameter fireStationParameter) {
        Optional<FireStation> optionalFireStation = fireStationRepository.getFireWithAddress(fireStationParameter.getAddress());

        if (optionalFireStation.isPresent()) {
            FireStation fireStation = optionalFireStation.get();

            FireStation uptdatedFireStation = new FireStation();
            uptdatedFireStation.setAddress(fireStation.getAddress());
            uptdatedFireStation.setStation(fireStationParameter.getStation());

            fireStationRepository.updateFireStation(fireStation, uptdatedFireStation);
        } else {
            System.out.println("FireStation not found");
        }
    }

}
