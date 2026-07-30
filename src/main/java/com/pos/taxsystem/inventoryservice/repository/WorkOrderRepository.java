package com.pos.taxsystem.inventoryservice.repository;

import com.pos.taxsystem.inventoryservice.model.WorkOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {
}