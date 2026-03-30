package com.hotel.event.model;

import com.hotel.event.enums.Country;
import com.hotel.event.enums.Language;
import com.hotel.event.enums.Hobby;

import java.time.LocalDate;
import java.time.Period;

public class Guest {

    private String name;
    private LocalDate dob;
    private Country country;
    private Language language;
    private Hobby hobby;

    // Constructor
    public Guest(String name, LocalDate dob, Country country, Language language, Hobby hobby) {
        this.name = name;
        this.dob = dob;
        this.country = country;
        this.language = language;
        this.hobby = hobby;
    }

    // Getters
    public String getName() {
        return name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Country getCountry() {
        return country;
    }

    public Language getLanguage() {
        return language;
    }

    public Hobby getHobby() {
        return hobby;
    }

    // Age Calculation
    public int getAge() {
        return Period.between(dob, LocalDate.now()).getYears();
    }

    // toString (for printing)
    @Override
    public String toString() {
        return name + " | " + country + " | " + language + " | " + hobby + " | Age: " + getAge();
    }
}