package com.pos.taxsystem.inventoryservice.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "machines")
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String serialNumber; // e.g., "MC-JUKI-001"

    private String name;
    private String category; // e.g., "Sewing", "Cutting", "Overlock"

    @Enumerated(EnumType.STRING)
    private MachineStatus status = MachineStatus.OPERATIONAL;

    private LocalDate lastMaintenanceDate;

    @ManyToOne
    @JoinColumn(name = "plant_id")
    private Plant plant;

    public enum MachineStatus {
        OPERATIONAL, UNDER_MAINTENANCE, CRITICAL, DECOMMISSIONED
    }

    public Machine() {}

    public Machine(String serialNumber, String name, String category, Plant plant) {
        this.serialNumber = serialNumber;
        this.name = name;
        this.category = category;
        this.plant = plant;
        this.lastMaintenanceDate = LocalDate.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public MachineStatus getStatus() { return status; }
    public void setStatus(MachineStatus status) { this.status = status; }
    public LocalDate getLastMaintenanceDate() { return lastMaintenanceDate; }
    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) { this.lastMaintenanceDate = lastMaintenanceDate; }
    public Plant getPlant() { return plant; }
    public void setPlant(Plant plant) { this.plant = plant; }
}