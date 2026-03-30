package com.hotel.event.service;

import com.hotel.event.model.Guest;
import com.hotel.event.enums.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EventService {

    // Main method to run logic
    public void execute() {
        List<Guest> guests = populateGuests();
        filterGuests(guests);
    }

    // Step 1: Create guest data
    public List<Guest> populateGuests() {

        List<Guest> list = new ArrayList<>();

        list.add(new Guest("John", LocalDate.of(1990, 5, 10), Country.USA, Language.ENGLISH, Hobby.MUSIC));
        list.add(new Guest("Maria", LocalDate.of(1985, 8, 20), Country.SPAIN, Language.SPANISH, Hobby.DANCE));
        list.add(new Guest("Carlos", LocalDate.of(2000, 3, 15), Country.SPAIN, Language.SPANISH, Hobby.MUSIC));
        list.add(new Guest("Li Wei", LocalDate.of(1950, 7, 25), Country.CHINA, Language.CHINESE, Hobby.READ));
        list.add(new Guest("Pierre", LocalDate.of(1995, 12, 5), Country.FRANCE, Language.FRENCH, Hobby.SPORTS));
        list.add(new Guest("Anna", LocalDate.of(1940, 6, 30), Country.GERMANY, Language.GERMAN, Hobby.TRAVEL));
        list.add(new Guest("Sofia", LocalDate.of(2002, 11, 2), Country.SPAIN, Language.SPANISH, Hobby.DRINK));

        return list;
    }

    // Step 2: Apply filters using Java 8
    public void filterGuests(List<Guest> list) {

        // Spain + Music or Dance
        System.out.println("\nSpain + Music/Dance:");
        list.stream()
                .filter(g -> g.getCountry() == Country.SPAIN &&
                        (g.getHobby() == Hobby.MUSIC || g.getHobby() == Hobby.DANCE))
                .forEach(System.out::println);

        // Drink + Age > 18
        System.out.println("\nDrink + Age > 18:");
        list.stream()
                .filter(g -> g.getHobby() == Hobby.DRINK && g.getAge() > 18)
                .forEach(System.out::println);

        // France + Sports
        System.out.println("\nFrance + Sports:");
        list.stream()
                .filter(g -> g.getCountry() == Country.FRANCE &&
                        g.getHobby() == Hobby.SPORTS)
                .forEach(System.out::println);

        // Age > 70 count
        long count = list.stream()
                .filter(g -> g.getAge() > 70)
                .count();

        System.out.println("\nGuests age > 70: " + count);

        // Chinese + Read
        System.out.println("\nChinese + Read:");
        list.stream()
                .filter(g -> g.getLanguage() == Language.CHINESE &&
                        g.getHobby() == Hobby.READ)
                .forEach(System.out::println);
    }
}