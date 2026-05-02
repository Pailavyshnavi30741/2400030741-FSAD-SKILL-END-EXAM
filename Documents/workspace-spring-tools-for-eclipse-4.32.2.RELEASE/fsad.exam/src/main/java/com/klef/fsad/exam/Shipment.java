package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="shipment")
public class Shipment {
    @Id
    private int id;
    private String category;
    private String date;
    private String status;
    private String location;

    public Shipment() {}

    public Shipment(int id, String category, String date, String status, String location) {
        this.id = id;
        this.category = category;
        this.date = date;
        this.status = status;
        this.location = location;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
