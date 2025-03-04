package com.example.p5premiereapplicationweb.model.response;

import com.example.p5premiereapplicationweb.model.Person;
import lombok.ToString;

import java.util.List;

@ToString
public class ChildAlertResponseDTO {
    private String firstName;
    private String lastName;
    private int age;
    private List<Person> othersPersonsAtHome;

    public ChildAlertResponseDTO(String firstName, String lastName, int age, List<Person> otherPersonsList) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.othersPersonsAtHome = otherPersonsList;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<Person> getOthersPersonsAtHome() {
        return othersPersonsAtHome;
    }

    public void setOthersPersonsAtHome(List<Person> othersPersonsAtHome) {
        this.othersPersonsAtHome = othersPersonsAtHome;
    }

}

