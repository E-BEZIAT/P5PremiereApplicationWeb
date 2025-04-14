package com.example.p5premiereapplicationweb.repository;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.Person;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static com.example.p5premiereapplicationweb.service.FireStationService.FIRE_STATIONS;
import static com.example.p5premiereapplicationweb.service.PersonService.PERSONS;

@Service
public class FireStationRepository {

    /**
     * Get all the Person served by the Firestation
     * @param stationNumber
     * @return
     */
    public List<Person> getPersonsWithFireStations(int stationNumber) {
        List<String> addresses = FIRE_STATIONS.stream()
                .filter(fs -> fs.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();

        return PERSONS.stream()
                .filter(person -> addresses.contains(person.getAddress()))
                .collect(Collectors.toList());
    }

    /**
     * Get the phone numbers of residents served by a Firestation
     * @param stationNumber
     * @return
     */
    public List<String> getPhoneNumberWithFireStations(int stationNumber) {
        List<String> addresses = FIRE_STATIONS.stream()
                .filter(fs -> fs.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();

        return PERSONS.stream()
                .filter(person -> addresses.contains(person.getAddress()))
                .map(Person::getPhone)
                .collect(Collectors.toList());
    }

    /**
     * Get the Firestation number who served an address
     * @param address
     * @return
     */
    public int getFireStationByAddress(String address) {
        for (FireStation fireStation : FIRE_STATIONS) {
            if (fireStation.getAddress().equals(address)) {
                return fireStation.getStation();
            }
        }
        return -1;
    }

    /**
     * Get all addresses served by a Firestation
     * @param stations
     * @return
     */
    public List<String> getAddressByFireStation(List<Integer> stations) {
        return FIRE_STATIONS.stream()
                .filter(fs -> stations.contains(fs.getStation()))
                .map(FireStation::getAddress)
                .toList();
    }

    /**
     * Get the Firestation who served an address
     * @param address
     * @return
     */
    public FireStation getFireWithAddress(String address) {
        return FIRE_STATIONS.stream()
                .filter(fs -> fs.getAddress().equals(address))
                .findFirst().orElseThrow();
    }

    /**
     * Add a Firestation to a list
     * @param fireStation
     */
    public void saveFireStation(FireStation fireStation) {
        FIRE_STATIONS.add(fireStation);
    }

    /**
     * Delete a Firestation from a list
     * @param address
     * @param stationNumber
     */
    public void deleteFireStation(String address, int stationNumber) {
        FIRE_STATIONS.removeIf(fs -> fs.getAddress().equals(address) && fs.getStation() == stationNumber);
    }
}
