package com.example.p5premiereapplicationweb.model;

import java.util.List;

public class JSON {

    private List<String> persons;
    private List<String> firestations;
    private List<String> medicalrecords;

    public List<String> getPersons() {
        return persons;
    }

    public void setPersons(List<String> persons) {
        this.persons = persons;
    }

    public List<String> getFirestations() {
        return firestations;
    }

    public void setFirestations(List<String> firestations) {
        this.firestations = firestations;
    }

    public List<String> getMedicalrecords() {
        return medicalrecords;
    }

    public void setMedicalrecords(List<String> medicalrecords) {
        this.medicalrecords = medicalrecords;
    }

    @Override
    public String toString() {
        return "JSON{" + "persons= " + getPersons() + ", firestations= " + getFirestations() + ", medicalrecords= " + getMedicalrecords() + "}";
    }
}
