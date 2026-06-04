package com.arvianix.backend.controller;

import com.arvianix.backend.model.entity.ServiceTicket;
import com.arvianix.backend.service.ServiceTicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin("*")
public class ServiceTicketController {

    private final ServiceTicketService service;

    public ServiceTicketController(ServiceTicketService service) {
        this.service = service;
    }

    @GetMapping
    public List<ServiceTicket> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ServiceTicket getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ServiceTicket create(@RequestBody ServiceTicket ticket) {
        return service.create(ticket);
    }

    @PutMapping("/{id}/status")
    public ServiceTicket updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {
        return service.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}