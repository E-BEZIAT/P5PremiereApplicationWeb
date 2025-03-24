package com.example.p5premiereapplicationweb.model;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class FireStation {

    private String address;
    private int station;

    /**public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getStation() {
        return station;
    }

    public void setStation(int station) {
        this.station = station;
    }**/
}
