package com.springboot.practice.introduction.service;

import com.springboot.practice.introduction.model.Country;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service // This Service annotation indicates that this class is a service component that should be available to other
// componenets for injection. Note that in this repository there is no explicit creation of this class or the HelloWorldController class.
// Instead, by using the @Service and @Controller annotation, Spring will automatically create these and utilize them. This allows for
// quick and easy creation of web services.
public class RandomCountryService {

    private final List<Country> countries = new ArrayList<>();
    private final Random random = new Random();


    // This method can be largely ignored at this point. It just produces a random country. Mostly AI generated since the implementation doesn't matter
    @PostConstruct
    public void init() {
        // Load from countries.txt into the in-memory list
        try (InputStream is = new ClassPathResource("countries.txt").getInputStream();
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    countries.add(new Country(line));
                }
            }
        } catch (IOException e) {
            // fallback list if resource not found
            countries.add(new Country("United States"));
            countries.add(new Country("Canada"));
            countries.add(new Country("Mexico"));
        }
    }
}
