package com.pos.taxsystem.inventoryservice.controller;

import com.pos.taxsystem.inventoryservice.model.WorkOrder;
import com.pos.taxsystem.inventoryservice.repository.WorkOrderRepository;
import com.pos.taxsystem.inventoryservice.service.WorkOrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workorders")
public class WorkOrderController {

    private final WorkOrderService workOrderService;
    private final WorkOrderRepository workOrderRepository;

    public WorkOrderController(WorkOrderService workOrderService, WorkOrderRepository workOrderRepository) {
        this.workOrderService = workOrderService;
        this.workOrderRepository = workOrderRepository;
    }

    // GET /api/workorders -> List all work orders
    @GetMapping
    public List<WorkOrder> getAllWorkOrders() {
        return workOrderRepository.findAll();
    }

    // POST /api/workorders -> Triggers business logic (updates machine status)
    @PostMapping
    public WorkOrder createWorkOrder(
            @RequestParam Long machineId,
            @RequestParam String description,
            @RequestParam WorkOrder.Priority priority) {
        return workOrderService.createWorkOrder(machineId, description, priority);
    }
}