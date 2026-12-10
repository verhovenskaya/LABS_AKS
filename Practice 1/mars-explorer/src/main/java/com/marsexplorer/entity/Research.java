
package com.marsexplorer.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "researches")
public class Research {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "research_date", nullable = false)
    private LocalDate researchDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mission_id", nullable = false)
    private Mission mission;

    public Research() {
    }

    public Research(String title, String description,
                    LocalDate researchDate, Mission mission) {
        this.title = title;
        this.description = description;
        this.researchDate = researchDate;
        this.mission = mission;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getResearchDate() {
        return researchDate;
    }

    public void setResearchDate(LocalDate researchDate) {
        this.researchDate = researchDate;
    }

    public Mission getMission() {
        return mission;
    }

    public void setMission(Mission mission) {
        this.mission = mission;
    }
}
