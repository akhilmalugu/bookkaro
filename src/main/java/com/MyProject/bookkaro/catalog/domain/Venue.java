package com.MyProject.bookkaro.catalog.domain;


import com.MyProject.bookkaro.common.domain.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name="venue")
public class Venue extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Column(nullable = false ,length = 100)
    private String name;

    @Column(nullable = false ,length = 50)
    private String city;

    @Column(length = 255)
    private String address;

    //jpa requires no arg constructor

    protected Venue() {
    }


    public Venue(String name, String city, String address) {
        this.name = name;
        this.city = city;
        this.address = address;
    }

    protected void updateDetails(String name, String city, String address) {
        this.name = name;
        this.city = city;
        this.address = address;
    }



}
