package com.example.p5premiereapplicationweb.model;

import lombok.Data;
import lombok.ToString;

import java.util.List;
@Data
public class SafetyNetData {

    private List<Person> persons;
    private List<FireStation> firestations;
    private List<MedicalRecord> medicalrecords;

    public List<Person> getPersons() {
        return persons;
    }

    public void setPersons(List<Person> persons) {
        this.persons = persons;
    }

    public void addPerson(Person person) {
        this.persons.add(person);
    }

    public List<FireStation> getFirestations() {
        return firestations;
    }

    public void setFirestations(List<FireStation> firestations) {
        this.firestations = firestations;
    }

    public void addFirestation(FireStation firestation) {
        this.firestations.add(firestation);
    }

    public List<MedicalRecord> getMedicalrecords() {
        return medicalrecords;
    }

    public void setMedicalrecords(List<MedicalRecord> medicalrecords) {
        this.medicalrecords = medicalrecords;
    }

    public void addMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalrecords.add(medicalRecord);
    }
}
