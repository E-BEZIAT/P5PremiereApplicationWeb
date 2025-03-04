package com.example.p5premiereapplicationweb.model.response;

import com.example.p5premiereapplicationweb.model.MedicalRecord;

public class PersonInfoDTO {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private int age;
    private MedicalRecord medicalRecord;

    public PersonInfoDTO(String firstName, String lastName, String phoneNumber, int age, MedicalRecord medicalRecord) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.age = age;
        this.medicalRecord = medicalRecord;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalRecord = medicalRecord;
    }
}
