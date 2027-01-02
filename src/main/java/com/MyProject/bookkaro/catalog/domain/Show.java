package com.MyProject.bookkaro.catalog.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

//a show = THIS movie on THIS screen at THIS time, for THIS price.
@Entity
@Table(name = "show_",   //"show" collides with SQL keywords in some tools - trailing _ avoids pain
        indexes = {
                //the overlap check and the browse APIs both search by screen+time -
                //an index turns those from table scans into lookups
                @Index(name = "idx_show_screen_start", columnList = "screen_id,start_time"),
                @Index(name = "idx_show_movie_start", columnList = "movie_id,start_time")
        })
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "screen_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_show_screen"))
    private Screen screen;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "movie_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_show_movie"))
    private Movie movie;

    //LocalDateTime = the WALL-CLOCK time at the venue ("7:30 PM show").
    //Audit columns use Instant (a moment); a cinema schedule is genuinely
    //a local wall-clock concept. Multi-timezone chains revisit this choice.
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    //stored, not computed: the overlap query needs it IN SQL
    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    //money as an integer (whole rupees) - never float/double for money.
    //(production systems use minor units: paise/cents. same idea.)
    @Column(name = "price_inr", nullable = false)
    private int priceInr;

    //JPA requires no args constructor
    protected Show(){}

    public Show(Screen screen, Movie movie, LocalDateTime startTime,
                LocalDateTime endTime, int priceInr){
        this.screen = screen;
        this.movie = movie;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priceInr = priceInr;
    }

    public Long getId() { return id; }
    public Screen getScreen() { return screen; }
    public Movie getMovie() { return movie; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public int getPriceInr() { return priceInr; }
}