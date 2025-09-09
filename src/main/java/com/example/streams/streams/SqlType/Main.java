package com.example.streams.streams.SqlType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

class Event {
    String name;
    LocalDate date;

    public Event(String name, LocalDate date) {
        this.name = name;
        this.date = date;
    }

    public LocalDate getDate() {
        return date;
    }

    public String toString() {
        return name + " on " + date;
    }
}

//Available Comparisons for LocalDate / LocalDateTime:
//isAfter(date)
//.filter(e -> e.getDateTime().isBefore(LocalDateTime.now()))
//isBefore(date).filter(e -> e.getCreatedDate().before(new Date()))
//
//isEqual(date)

public class Main {
    public static void main(String[] args) {
        List<Event> events = List.of(
                new Event("Java Workshop", LocalDate.of(2024, 12, 10)),
                new Event("Spring Boot Webinar", LocalDate.of(2025, 1, 15)),
                new Event("AI Hackathon", LocalDate.of(2025, 7, 1))
        );

        LocalDate filterDate = LocalDate.of(2025, 1, 1);

        List<Event> futureEvents = events.stream()
                .filter(e -> e.getDate().isAfter(filterDate))
                .collect(Collectors.toList());

        futureEvents.forEach(System.out::println);
    }
}

 class DateFormatExample {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM, dd, yyyy");

        String formattedDate = date.format(formatter);
        System.out.println("Formatted Date: " + formattedDate);
    }
}

