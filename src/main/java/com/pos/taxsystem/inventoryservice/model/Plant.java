package com.pos.taxsystem.inventoryservice.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "plants")
public class Plant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String plantCode; // e.g., "PLANT-A"

    private String location;
    private String managerName;

    @OneToMany(mappedBy = "plant", cascade = CascadeType.ALL)
    private List<Machine> machines;

    public Plant() {}

    public Plant(String plantCode, String location, String managerName) {
        this.plantCode = plantCode;
        this.location = location;
        this.managerName = managerName;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPlantCode() { return plantCode; }
    public void setPlantCode(String plantCode) { this.plantCode = plantCode; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }
}