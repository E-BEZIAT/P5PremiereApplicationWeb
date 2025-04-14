package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.service.DataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/data")
public class DataController {

    private DataService dataService;

    @GetMapping("/init")
    public void initData() {
       dataService.initData();
    }
}
