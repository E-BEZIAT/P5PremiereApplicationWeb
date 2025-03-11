package com.example.p5premiereapplicationweb.repository;

import com.example.p5premiereapplicationweb.model.Person;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.example.p5premiereapplicationweb.service.PersonService.PERSONS;

@Service
public class PersonRepository {

    public List<Person> getPersonsWithAddress(String address) {
        return PERSONS.stream()
                .filter(pAddress -> pAddress.getAddress().equals(address))
                .toList();
    }

    public List<Person> getPersonsWithLastName(String lastName) {
        return PERSONS.stream()
                .filter(pLastName -> pLastName.getLastName().equals(lastName))
                .toList();
    }

    public Optional<Person> getPersonsWithFirstNameAndLastName(String firstName, String lastName) {
        return PERSONS.stream()
                .filter(p -> p.getFirstName().equals(firstName) && p.getLastName().equals(lastName))
                .findFirst();
    }

    public List<String> getEmailsFromCity(String city) {
        return PERSONS.stream()
                .filter(pCity -> pCity.getCity().equals(city))
                .map(Person::getEmail)
                .toList();
    }

    public void savePerson(Person person) {
        PERSONS.add(person);
    }

    public void deletePerson(String firstName, String lastName) {
        PERSONS.removeIf(p -> p.getFirstName().equals(firstName)&& p.getLastName().equals(lastName));
    }

    public void updatePerson(Person person, Person updatedPerson) {
        int index = PERSONS.indexOf(person);
        if (index != -1) {
            PERSONS.set(index, updatedPerson);
        }
    }
}
