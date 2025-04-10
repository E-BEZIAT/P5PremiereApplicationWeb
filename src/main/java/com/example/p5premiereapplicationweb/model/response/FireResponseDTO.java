package com.example.p5premiereapplicationweb.model.response;

import com.example.p5premiereapplicationweb.model.MedicalRecord;
import lombok.ToString;

@ToString
public class FireResponseDTO {
    private String firstName;
    private String lastName;
    private String phone;
    private int age;
    private int fireStationNumber;
    private MedicalRecord medicalRecord;

     public FireResponseDTO(String firstName,
                            String lastName,
                            String phone,
                            int age,
                            int fireStationNumber,
                            MedicalRecord medicalRecord
     ) {
         this.firstName = firstName;
         this.lastName = lastName;
         this.phone = phone;
         this.age = age;
         this.fireStationNumber = fireStationNumber;
         this.medicalRecord = medicalRecord;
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

    public String getPhone() {
         return phone;
    }

    public void setPhone(String phone) {
         this.phone = phone;
    }

    public int getAge() {
         return age;
    }

    public void setAge(int age) {
         this.age = age;
    }

    public int getFireStationNumber() {
         return fireStationNumber;
    }

    public void setFireStationNumber(int fireStationNumber) {
         this.fireStationNumber = fireStationNumber;
    }

    public MedicalRecord getMedicalRecord() {
         return medicalRecord;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) {
         this.medicalRecord = medicalRecord;
    }
}
