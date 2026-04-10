package com.saroja.studentapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;

    // Empty constructor — JPA needs this!
    public Student() {}

    // Constructor
    public Student(int id, String name, String email) {
        this.id    = id;
        this.name  = name;
        this.email = email;
    }

    // Getters
    public int getId()       { return id; }
    public String getName()  { return name; }
    public String getEmail() { return email; }

    // Setters
    public void setId(int id)        { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String e)   { this.email = e; }
}

