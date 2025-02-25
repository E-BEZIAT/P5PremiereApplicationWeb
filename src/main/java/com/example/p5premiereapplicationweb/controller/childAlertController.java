package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.service.SafetyNetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/childAlert")
public class childAlertController {

    private final SafetyNetService safetyNetService;

    @Lazy
    @Autowired
        public childAlertController(SafetyNetService safetyNetService) {
        this.safetyNetService = safetyNetService;
    }

    @GetMapping
    public Map<String, Object> getChildByAddress(@RequestParam String address) {

        List<Person> persons = safetyNetService.getPersonsWithAddress(address);
        List<Map<String, Object>> childrenList = persons.stream()
                .filter(p -> safetyNetService.getAge(p.getFirstName(), p.getLastName()) < 18)
                .map(child -> {
                    Map<String, Object> childMap = new HashMap<>();
                    childMap.put("firstName", child.getFirstName());
                    childMap.put("lastName", child.getLastName());
                    childMap.put("age", safetyNetService.getAge(child.getFirstName(), child.getLastName()));
                    return childMap;
                })
                .toList();
        List<Map<String, Object>> adultsList = persons.stream()
                .filter(member -> safetyNetService.getAge(member.getFirstName(), member.getLastName()) > 18)
                .map(member -> {
                    Map<String, Object> memberMap = new HashMap<>();
                    memberMap.put("firstName", member.getFirstName());
                    memberMap.put("lastName", member.getLastName());
                    memberMap.put("phone", member.getPhone());
                    return memberMap;
                })
                .toList();

        if(childrenList.isEmpty()) {
            return Map.of();
        }


        Map<String, Object> childByAddress = new HashMap<>();
        childByAddress.put("adults", adultsList);
        childByAddress.put("children", childrenList);

        return childByAddress;
    }
}
