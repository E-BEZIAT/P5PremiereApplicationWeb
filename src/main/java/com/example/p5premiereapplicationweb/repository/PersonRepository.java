package com.example.p5premiereapplicationweb.repository;

import com.example.p5premiereapplicationweb.model.Person;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.p5premiereapplicationweb.service.PersonService.PERSONS;

@Service
public class PersonRepository {

    /**
     * Get all persons from an address
     * @param address
     * @return
     */
    public List<Person> getPersonsWithAddress(String address) {
        return PERSONS.stream()
                .filter(pAddress -> pAddress.getAddress().equals(address))
                .toList();
    }

    /**
     * Get all persons from a lastname
     * @param lastName
     * @return
     */
    public List<Person> getPersonsWithLastName(String lastName) {
        return PERSONS.stream()
                .filter(pLastName -> pLastName.getLastName().equals(lastName))
                .toList();
    }

    /**
     * Get the person informations from a firstname and a lastname
     * @param firstName
     * @param lastName
     * @return
     */
    public Person getPersonsWithFirstNameAndLastName(String firstName, String lastName) {
        return PERSONS.stream()
                .filter(p -> p.getFirstName().equals(firstName) && p.getLastName().equals(lastName))
                .findFirst()
                .orElse(null);
    }

    /**
     * Get all emails from a city
     * @param city
     * @return
     */
    public List<String> getEmailsFromCity(String city) {
        return PERSONS.stream()
                .filter(pCity -> pCity.getCity().equals(city))
                .map(Person::getEmail)
                .toList();
    }

    /**
     * Add a person to a list
     * @param person
     */
    public void savePerson(Person person) {
        PERSONS.add(person);
        System.out.println("Personne ajoutée : " + person);
    }

    /**
     * Delete a person from a list
     * @param firstName
     * @param lastName
     */
    public void deletePerson(String firstName, String lastName) {
        PERSONS.removeIf(p -> p.getFirstName().equals(firstName)&& p.getLastName().equals(lastName));
    }
}
