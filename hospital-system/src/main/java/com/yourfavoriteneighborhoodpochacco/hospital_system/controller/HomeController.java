package com.yourfavoriteneighborhoodpochacco.hospital_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Hospital System is up and running!";
    }
}
