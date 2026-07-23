package com.springboot.practice.introduction.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // This entity annotation indicates that this class is a JPA entity and thus is mapped to a database table. That is,
// this class is mapped 1:1 to a database table.
@Data // This Data annotation is a lombok annotation. It generates getters, setters, equals, hashCode, and toString methods.
@AllArgsConstructor // This all args constructor generates an all args constructor.
@NoArgsConstructor // This generates a no argument constructor

// This below class has no fields. You will need to add fields to this class to enable the rest of the application to succeed.
// Since the @Data and @AllArgsConstructors are present, you only need to add fields to this class.

// Add a string field titled name and an int field titled timesAccessed. Use annotations to mark the name field as the primary key (unique identifier)
// and for the timesAccessed field add an annotation to mark it as a column that cannot be null.
public class Country {
}
