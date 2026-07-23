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
@Slf4j // Annotation to add easy logging
public class HelloWorldController {

    private final RandomCountryService randomCountryService;

    @Autowired
    public HelloWorldController(RandomCountryService randomCountryService) {
        this.randomCountryService = randomCountryService;
    }

    public String hello() {
        return "Hello World";
    }

    @GetMapping("/hello/country")
    public String helloRandom() {
        Country country = randomCountryService.getRandomCountry();
        String name = (country != null && country.getName() != null) ? country.getName() : "World";
        return "Hello " + name + "\n";
    }

    // This Method does the same as the above Get Mapped method, however it will modify the database as well. Due to this,
    // It should use a POST request as resources are modified or created. Use a POST annotation to expose this method as a POST endpoint
    // with a uri of "/hello/country". Afterwards take a look into the getRandomCountryAndIncrement method in the RandomCountryService class.
    public String helloRandomPost() {
        Country country = randomCountryService.getRandomCountryAndIncrement();
        String name = (country != null && country.getName() != null) ? country.getName() : "World";
        return "Hello " + name + "\n";
    }

    // After you review the RandomCountryService and fix the missing fields in the Country model, write a new method that retrieves
    // the frequently accessed countries. Use a GET mapping to expose the method via GET requests. Use the .getFrequentlyAccessCountries method
    // to retrieve the countries that have been accessed more than once and return them.

}
