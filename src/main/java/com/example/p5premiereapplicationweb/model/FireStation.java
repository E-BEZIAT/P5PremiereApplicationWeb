package com.example.p5premiereapplicationweb.model;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class FireStation {

    private String address;
    private int station;

    public FireStation(String address, int station) {
        this.address = address;
        this.station = station;
    }

    public FireStation(String address) {
        this.address = address;
        this.station = 12;
    }

    public FireStation() {}
}
