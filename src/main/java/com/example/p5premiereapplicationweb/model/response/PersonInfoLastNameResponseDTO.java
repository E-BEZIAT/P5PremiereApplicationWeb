package com.example.p5premiereapplicationweb.model.response;

import com.example.p5premiereapplicationweb.model.MedicalRecord;

public class PersonInfoLastNameResponseDTO {
    private String lastName;
    private String address;
    private int age;
    private String email;
    private MedicalRecord medicalRecord;

    public PersonInfoLastNameResponseDTO(String lastName,
                                         String address,
                                         int age,
                                         String email,
                                         MedicalRecord medicalRecord
    ) {
        this.lastName = lastName;
        this.address = address;
        this.age = age;
        this.email = email;
        this.medicalRecord = medicalRecord;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalRecord = medicalRecord;
    }
}
