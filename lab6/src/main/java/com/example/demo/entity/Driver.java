package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Driver extends Employee {
    private String licenseCategory;
    private int experienceYears;

    public Driver(int id, String fullName, int age, String licenseCategory, int experienceYears) {
        super(id, fullName, age);
        this.licenseCategory = licenseCategory;
        this.experienceYears = experienceYears;
    }

}
