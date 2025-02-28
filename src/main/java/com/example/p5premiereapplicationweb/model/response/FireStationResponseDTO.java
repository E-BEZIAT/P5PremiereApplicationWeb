package com.example.p5premiereapplicationweb.model.response;

import com.example.p5premiereapplicationweb.model.Person;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;
//@AllArgsConstructor
//@NoArgsConstructor
@ToString
public class FireStationResponseDTO {
    private List<Person> persons;
    private int adultCount;
    private int childCount;

    public FireStationResponseDTO(List<Person> persons, int adultCount, int childCount) {
        this.persons = persons;
        this.adultCount = adultCount;
        this.childCount = childCount;
    }
    public List<Person> getPersons() {
        return persons;
    }

    public void setPersons(List<Person> persons) {
        this.persons = persons;
    }

    public int getAdultCount() {
        return adultCount;
    }

    public void setAdultCount(int adultCount) {
        this.adultCount = adultCount;
    }

    public int getChildCount() {
        return childCount;
    }

    public void setChildCount(int childCount) {
        this.childCount = childCount;
    }
}
