package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "delivery")
public class Delivery {

    @Id
    @Column(nullable = false)
    private Long id;               // Delivery ID provided manually

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String status;

    // Additional attributes
    private String destination;
    private Double weight;

    // Constructors
    public Delivery() {}

    public Delivery(Long id, String name, LocalDate date, String status, String destination, Double weight) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.destination = destination;
        this.weight = weight;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
}