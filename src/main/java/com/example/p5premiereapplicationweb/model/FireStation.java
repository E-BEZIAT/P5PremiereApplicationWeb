package com.example.p5premiereapplicationweb.model;

public class FireStation {

    private String address;
    private int station;

    public String getAddress() {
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
    }

    @Override
    public String toString() {
        return "FireStation{" + "address=" + getAddress() + ", station=" + getStation() + '}';
    }
}
