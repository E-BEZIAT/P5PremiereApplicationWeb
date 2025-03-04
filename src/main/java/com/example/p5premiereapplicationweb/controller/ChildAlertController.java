package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.response.ChildAlertResponseDTO;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/childAlert")
public class ChildAlertController {

    private final PersonService personService;;

    @Lazy
    @Autowired
        public ChildAlertController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    public List<ChildAlertResponseDTO> getChildByAddress(@RequestParam String address) {
        return personService.getListOfChildAlerts(address);
    }
}
