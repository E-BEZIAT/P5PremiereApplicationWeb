package com.example.p5premiereapplicationweb.model.response;

import java.util.List;

public class PersonsByAddressDTO {
    private String address;
    private List<PersonInfoDTO> residents;

    public PersonsByAddressDTO(String address, List<PersonInfoDTO> residents) {
        this.address = address;
        this.residents = residents;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<PersonInfoDTO> getResidents() {
        return residents;
    }

    public void setResidents(List<PersonInfoDTO> residents) {
        this.residents = residents;
    }
}
