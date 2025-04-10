package com.example.p5premiereapplicationweb.model.response;

import java.util.List;

public class CommunityEmailResponseDTO {
    private List<String> email;

    public CommunityEmailResponseDTO(List<String> email) {
        this.email = email;
    }

    public List<String> getEmail() {
        return email;
    }

    public void setEmail(List<String> email) {
        this.email = email;
    }
}
