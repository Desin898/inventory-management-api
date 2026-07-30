package com.pos.taxsystem.inventoryservice.service;

import com.pos.taxsystem.inventoryservice.model.*;
import com.pos.taxsystem.inventoryservice.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorkOrderService {

    @Autowired
    private WorkOrderRepository workOrderRepository;

    @Autowired
    private MachineRepository machineRepository;

    @Autowired
    private SparePartRepository sparePartRepository;

    @Transactional
    public WorkOrder createWorkOrder(Long machineId, String description, WorkOrder.Priority priority) {
        Machine machine = machineRepository.findById(machineId)
                .orElseThrow(() -> new RuntimeException("Machine not found with ID: " + machineId));

        // Update Machine status when a work order is logged
        machine.setStatus(Machine.MachineStatus.UNDER_MAINTENANCE);
        machineRepository.save(machine);

        WorkOrder workOrder = new WorkOrder(description, priority, machine);
        return workOrderRepository.save(workOrder);
    }
}