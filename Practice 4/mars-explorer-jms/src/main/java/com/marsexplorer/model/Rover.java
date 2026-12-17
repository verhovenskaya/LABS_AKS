package com.marsexplorer.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "rovers")
public class Rover {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "launch_year", nullable = false)
    private Short launchYear;

    @Column(nullable = false, length = 30)
    private String status;

    @Column(name = "landing_date")
    private LocalDate landingDate;

    public Rover() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Short getLaunchYear() {
        return launchYear;
    }

    public void setLaunchYear(Short launchYear) {
        this.launchYear = launchYear;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getLandingDate() {
        return landingDate;
    }

    public void setLandingDate(LocalDate landingDate) {
        this.landingDate = landingDate;
    }
}