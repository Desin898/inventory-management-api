package com.pos.taxsystem.inventoryservice.repository;

import com.pos.taxsystem.inventoryservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // JpaRepository provides built-in CRUD operations:
    // .findAll(), .save(), .findById(), .deleteById() out of the box via Hibernate!
}