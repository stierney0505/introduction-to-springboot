package com.springboot.practice.introduction.controllers;

import com.springboot.practice.introduction.model.Country;
import com.springboot.practice.introduction.service.RandomCountryService;
import lombok.extern.slf4j.Slf4j;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@Slf4j
public class HelloWorldController {

    private final RandomCountryService randomCountryService;

    @Autowired
    public HelloWorldController(RandomCountryService randomCountryService) {
        this.randomCountryService = randomCountryService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/hello/country")
    public String helloRandom() {
        Country country = randomCountryService.getRandomCountry();
        String name = (country != null && country.getName() != null) ? country.getName() : "World";
        return "Hello " + name + "\n";
    }

    @PostMapping("/hello/country")
    public String helloRandomPost() {
        Country country = randomCountryService.getRandomCountryAndIncrement();
        String name = (country != null && country.getName() != null) ? country.getName() : "World";
        return "Hello " + name + "\n";
    }

    @GetMapping("/hello/accessed")
    public List<Country> getFrequentlyAccessedCountries() {
        log.info("Fetching countries accessed more than once");
        return randomCountryService.getFrequentlyAccessedCountries();
    }

    @DeleteMapping("/goodbye/{countryName}")
    public String resetCountryAccesses(@PathVariable String countryName) {
        log.info("Resetting accesses for country: {}", countryName);
        Country country = randomCountryService.resetCountryAccesses(countryName);
        if (country != null) {
            return countryName + " accesses reset to 0\n";
        } else {
            return "Country not found: " + countryName + "\n";
        }
    }
}
