package com.pos.taxsystem.inventoryservice.repository;

import com.pos.taxsystem.inventoryservice.model.SparePart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SparePartRepository extends JpaRepository<SparePart, Long> {
}