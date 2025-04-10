package com.example.p5premiereapplicationweb.model.response;

import java.util.List;

public class StationResponseDTO {

private int stations;
private List<PersonsByAddressDTO> personsByAddress;

    public StationResponseDTO(int stations, List<PersonsByAddressDTO> personsByAddress) {
        this.stations = stations;
        this.personsByAddress = personsByAddress;
    }

    public int getStations() {
        return stations;
    }

    public void setStations(int stations) {
        this.stations = stations;
    }

    public List<PersonsByAddressDTO> getPersonsByAddress() {
        return personsByAddress;
    }

    public void setPersonsByAddress(List<PersonsByAddressDTO> personsByAddress) {
        this.personsByAddress = personsByAddress;
    }
}
