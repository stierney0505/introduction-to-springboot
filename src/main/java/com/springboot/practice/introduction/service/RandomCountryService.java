package com.springboot.practice.introduction.service;

import com.springboot.practice.introduction.model.Country;
import com.springboot.practice.introduction.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class RandomCountryService {

    private final CountryRepository countryRepository;
    private final List<Country> countries = new ArrayList<>();
    private final Random random = new Random();

    @Autowired
    public RandomCountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @PostConstruct
    public void init() {
        // Load from countries.txt into the in-memory list
        try (InputStream is = new ClassPathResource("countries.txt").getInputStream();
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    countries.add(new Country(line, 0));
                }
            }
        } catch (IOException e) {
            // fallback list if resource not found
            countries.add(new Country("United States", 0));
            countries.add(new Country("Canada", 0));
            countries.add(new Country("Mexico", 0));
        }

        // Seed H2 database if it's currently empty. H2 database is a local, in-memory relational database hosting by Spring for testing.
        if (countryRepository.count() == 0) {
            List<Country> countriesToSeed = new ArrayList<>();
            for (Country c : countries) {
                countriesToSeed.add(new Country(c.getName(), 0));
            }
            countryRepository.saveAll(countriesToSeed);
        }
    }

    // This method only retrieves a random country from the list of countries
    public Country getRandomCountry() {
        if (countries.isEmpty()) {
            return null;
        }
        return countries.get(random.nextInt(countries.size()));
    }

    @Transactional
    public Country getRandomCountryAndIncrement() {
        List<Country> allCountries = countryRepository.findAll();
        if (allCountries.isEmpty()) {
            return null;
        }
        Country country = allCountries.get(random.nextInt(allCountries.size()));
        country.setTimesAccessed(country.getTimesAccessed() + 1);
        return countryRepository.save(country);
    }

    @Transactional(readOnly = true)
    public List<Country> getFrequentlyAccessedCountries() {
        return countryRepository.findByTimesAccessedGreaterThan(1);
    }

    // Now write a new method in this service to set reset the number of country accesses
    // to 0. Remember to use a @Transactional annotation, as we are making database operations and
    // thus need than annotation to protect data integrity.

    // Also, this method should likely take in a string of the country whose accesses are getting reset.
    // Use a method from "countryRepository.XXXX" to find and modify the coutnry.
    // You can use countryRepository.save(countryObj) in the method to save your changes
}
