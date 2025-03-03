package com.example.p5premiereapplicationweb.model.response;

import lombok.ToString;

import java.util.List;
@ToString
public class PhoneAlertResponseDTO {
    private List<String> phoneNumbersList;

    public PhoneAlertResponseDTO(List<String> phoneNumbersList) {
        this.phoneNumbersList = phoneNumbersList;
    }

    public List<String> getPhoneNumbersList() {
        return phoneNumbersList;
    }
    public void setPhoneNumbersList(List<String> phoneNumbersList) {
        this.phoneNumbersList = phoneNumbersList;
    }

}
