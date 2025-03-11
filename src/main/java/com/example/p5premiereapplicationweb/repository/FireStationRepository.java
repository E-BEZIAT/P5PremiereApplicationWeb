package com.example.p5premiereapplicationweb.repository;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.Person;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.example.p5premiereapplicationweb.service.PersonService.FIRE_STATIONS;
import static com.example.p5premiereapplicationweb.service.PersonService.PERSONS;

@Service
public class FireStationRepository {


    public List<Person> getPersonsWithFireStations(int stationNumber) {
        List<String> addresses = FIRE_STATIONS.stream() //filtre les FS par adresse
                .filter(fs -> fs.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();

        return PERSONS.stream()
                .filter(person -> addresses.contains(person.getAddress()))//Si les Person contiennent l'adresse souhaité (au dessus) alors Person est sélectionné
                .collect(Collectors.toList());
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

    public int getFireStationByAddress(String address) {
        for (FireStation fireStation : FIRE_STATIONS) {
            if (fireStation.getAddress().equals(address)) {
                return fireStation.getStation();
            }
        }
        return -1;
    }

    public List<String> getAddressByFireStation(List<Integer> stations) {
        return FIRE_STATIONS.stream()
                .filter(fs -> stations.contains(fs.getStation()))
                .map(FireStation::getAddress)
                .toList();
    }

    public Optional<FireStation> getFireWithAddress(String address) {
        return FIRE_STATIONS.stream()
                .filter(fs -> fs.getAddress().equals(address))
                .findFirst();
    }

    public void saveFireStation(FireStation fireStation) {
        FIRE_STATIONS.add(fireStation);
    }

    public void deleteFireStation(String address, int stationNumber) {
        FIRE_STATIONS.removeIf(fs -> fs.getAddress().equals(address) && fs.getStation() == stationNumber);
    }

    public void updateFireStation(FireStation fireStation, FireStation updatedFireStation) {
        int index = FIRE_STATIONS.indexOf(fireStation);
        if (index != -1) {
            FIRE_STATIONS.set(index, fireStation);
        }
    }
}
