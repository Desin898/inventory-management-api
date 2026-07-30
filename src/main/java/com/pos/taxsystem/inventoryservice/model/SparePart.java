package com.pos.taxsystem.inventoryservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "spare_parts")
public class SparePart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String partCode; // e.g., "SP-BELT-01"

    private String name;
    private Integer stockQuantity;
    private Integer minimumThreshold;
    private Double unitPrice;

    public SparePart() {}

    public SparePart(String partCode, String name, Integer stockQuantity, Integer minimumThreshold, Double unitPrice) {
        this.partCode = partCode;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.minimumThreshold = minimumThreshold;
        this.unitPrice = unitPrice;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPartCode() { return partCode; }
    public void setPartCode(String partCode) { this.partCode = partCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
    public Integer getMinimumThreshold() { return minimumThreshold; }
    public void setMinimumThreshold(Integer minimumThreshold) { this.minimumThreshold = minimumThreshold; }
    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }
}