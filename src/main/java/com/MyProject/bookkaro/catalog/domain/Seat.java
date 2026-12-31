package com.MyProject.bookkaro.catalog.domain;

import jakarta.persistence.*;

@Entity
@Table(
        name = "seat",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_seat_position",
                columnNames = {"screen_id", "row_label", "number"}
        )
)
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "screen_id", nullable = false, foreignKey = @ForeignKey(name = "fk_seat_screen"))
    private Screen screen;

    @Column(name = "row_label", nullable = false, length = 5)
    private String rowLabel;

    @Column(name = "number", nullable = false)
    private int seatNumber;

//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false, length = 20)
//    private SeatCategory category;

    protected Seat() {
    }

    public Seat(Screen screen, String rowLabel, int number) {
        this.screen = screen;
        this.rowLabel = rowLabel;
        this.seatNumber = number;
        //this.category = category;
    }

    public long getId() {
        return id;
    }

    public Screen getScreen() {
        return screen;
    }

    public String getRowLabel() {
        return rowLabel;
    }

    public int getSeatNumber() {
        return seatNumber;
    }



    public String label(){

        return rowLabel + "_"+  seatNumber;
    }
}
