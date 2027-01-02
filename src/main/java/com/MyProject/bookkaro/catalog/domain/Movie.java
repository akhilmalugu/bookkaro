package com.MyProject.bookkaro.catalog.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "movie",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_movie_title_language",
                columnNames = {"title", "language"})) //same film, many languages
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 50)
    private String language;

    @Column(length = 50)
    private String genre;

    //duration drives the show END time (start + duration + cleaning buffer),
    //which the overlap check in ShowService depends on
    @Column(name = "duration_minutes", nullable = false)
    private int durationMinutes;

    //JPA requires no args constructor
    protected Movie(){}

    public Movie(String title, String language, String genre, int durationMinutes){
        this.title = title;
        this.language = language;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
    }

    //dirty checking update - same pattern as Venue.updateDetails
    public void updateDetails(String title, String language, String genre, int durationMinutes){
        this.title = title;
        this.language = language;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public String getGenre() { return genre; }
    public int getDurationMinutes() { return durationMinutes; }
}