package com.pos.taxsystem.inventoryservice.controller;

import com.pos.taxsystem.inventoryservice.model.Machine;
import com.pos.taxsystem.inventoryservice.repository.MachineRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/machines")
public class MachineController {

    private final MachineRepository machineRepository;

    public MachineController(MachineRepository machineRepository) {
        this.machineRepository = machineRepository;
    }

    // GET /api/machines -> Fetch all machines (Loaded automatically from data.sql)
    @GetMapping
    public List<Machine> getAllMachines() {
        return machineRepository.findAll();
    }

    // GET /api/machines/{id} -> Fetch a single machine by ID
    @GetMapping("/{id}")
    public ResponseEntity<Machine> getMachineById(@PathVariable Long id) {
        return machineRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/machines -> Register a new production machine
    @PostMapping
    public Machine createMachine(@RequestBody Machine machine) {
        return machineRepository.save(machine);
    }
}