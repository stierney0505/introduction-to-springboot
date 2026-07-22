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

@RestController // Rest Controller Annotation indicates that this class is a controller that can servce HTTP REST Calls
@RequestMapping("/api") // Request Mapping Annotation can either be used at the class level to set a shared path, or at the method
                  // level to set a path + method for serving a HTTP Request
public class HelloWorldController {

    private final RandomCountryService randomCountryService;

    @Autowired
    public HelloWorldController(RandomCountryService randomCountryService) {
        this.randomCountryService = randomCountryService;
    }

    // Here is a hello world method. Use a request annotation to allow this method to service HTTP GET Requests
    // Use "/hello" as the request path. Afterwards, use "http://localhost:8080/api/hello" in your browser to access / use this method
    public String hello() {
        return "Hello World";
    }

    // After completing the above, write a new method with a Get annotation to return "hello + <RANDOMCOUNTRY>"
    // Below is a commented piece of code to produce a random country.

    //    Country country = randomCountryService.getRandomCountry();

}
