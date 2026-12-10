
package com.marsexplorer.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

    @OneToMany(mappedBy = "rover")
    private List<Mission> missions = new ArrayList<>();

    public Rover() {
    }

    public Rover(String name, Short launchYear, String status,
                 LocalDate landingDate) {
        this.name = name;
        this.launchYear = launchYear;
        this.status = status;
        this.landingDate = landingDate;
    }

    public Long getId() {
        return id;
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

    public List<Mission> getMissions() {
        return missions;
    }

    public void setMissions(List<Mission> missions) {
        this.missions = missions;
    }
}