package com.MyProject.bookkaro.catalog.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(
        name = "screen",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_screen_venue_name",
                columnNames = {"venue_id", "name"}
        )
)
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "venue_id", nullable = false, foreignKey = @ForeignKey(name = "fk_screen_venue"))
    private Venue venue;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(name = "row_count", nullable = false)
    private int rowCount;

    @Column(name = "seats_per_row", nullable = false)
    private int seatsPerRow;

    protected Screen() {
    }


    public Screen(Venue venue, @NotBlank @Size(max = 50) String name, @Max(value = 50, message = "Seats per row must be at most 50") int seatsPerRow, @Min(value = 1, message = "Number of rows must be at least 1") int rowCount) {
        this.venue = venue;
        this.name = name;
        this.seatsPerRow = seatsPerRow;
        this.rowCount = rowCount;
    }

    public long getId() {
        return id;
    }

    public Venue getVenue() {
        return venue;
    }

    public String getName() {
        return name;
    }

    public int getRowCount() {
        return rowCount;
    }


    public int getSeatsPerRow() {
        return seatsPerRow;
    }



}
