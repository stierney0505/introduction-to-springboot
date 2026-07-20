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
                    countries.add(new Country(line));
                }
            }
        } catch (IOException e) {
            // fallback list if resource not found
            countries.add(new Country("United States"));
            countries.add(new Country("Canada"));
            countries.add(new Country("Mexico"));
        }

        // Seed H2 database if it's currently empty
        if (countryRepository.count() == 0) {
            List<Country> countriesToSeed = new ArrayList<>();
            for (Country c : countries) {
                countriesToSeed.add(new Country(c.getName()));
            }
            countryRepository.saveAll(countriesToSeed);
        }
    }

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

    @Transactional
    public Country resetCountryAccesses(String name) {
        return countryRepository.findById(name)
                .map(country -> {
                    country.setTimesAccessed(0);
                    return countryRepository.save(country);
                })
                .orElse(null);
    }
}
