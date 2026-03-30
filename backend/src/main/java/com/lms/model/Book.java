package com.lms.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String author;
    private String category;
    private String status; // AVAILABLE / ISSUED
    private Double cost;
    private LocalDate procurementDate;

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getCost() { return cost; }
    public void setCost(Double cost) { this.cost = cost; }
    public LocalDate getProcurementDate() { return procurementDate; }
    public void setProcurementDate(LocalDate procurementDate) { this.procurementDate = procurementDate; }
}
