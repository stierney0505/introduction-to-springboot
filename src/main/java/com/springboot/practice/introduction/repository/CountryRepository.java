package com.springboot.practice.introduction.repository;

import com.springboot.practice.introduction.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // Repository annotation indicates that this interface is a Spring Data JPA repository. Basically, this
// interface will use JPA standards to interact with the database. All the low level operations are abstracted away by Spring Data JPA.
public interface CountryRepository extends JpaRepository<Country, String> {
    List<Country> findByTimesAccessedGreaterThan(int limit);
}
