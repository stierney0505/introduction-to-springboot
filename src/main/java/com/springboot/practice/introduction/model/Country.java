package com.springboot.practice.introduction.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

// Used for DB operations later. Ignore for now
@Entity
public class Country {
    @Id
    private String name;

    @Column(name = "times_accessed", nullable = false)
    private int timesAccessed = 0;

    public Country() {}

    public Country(String name) {
        this.name = name;
        this.timesAccessed = 0;
    }

    public Country(String name, int timesAccessed) {
        this.name = name;
        this.timesAccessed = timesAccessed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTimesAccessed() {
        return timesAccessed;
    }

    public void setTimesAccessed(int timesAccessed) {
        this.timesAccessed = timesAccessed;
    }

    @Override
    public String toString() {
        return name + " (" + timesAccessed + " accesses)";
    }
}
