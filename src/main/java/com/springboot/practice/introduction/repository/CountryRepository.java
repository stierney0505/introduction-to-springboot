package com.springboot.practice.introduction.repository;

import com.springboot.practice.introduction.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<Country, String> {
    List<Country> findByTimesAccessedGreaterThan(int limit);
}
