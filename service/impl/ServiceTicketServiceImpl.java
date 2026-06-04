package com.arvianix.backend.service.impl;

import com.arvianix.backend.model.entity.ServiceTicket;
import com.arvianix.backend.model.enums.TicketStatus;
import com.arvianix.backend.repository.ServiceTicketRepository;
import com.arvianix.backend.service.ServiceTicketService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServiceTicketServiceImpl implements ServiceTicketService {

    private final ServiceTicketRepository repository;

    public ServiceTicketServiceImpl(ServiceTicketRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ServiceTicket> getAll() {
        return repository.findAll();
    }

    @Override
    public ServiceTicket getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado"));
    }

    @Override
    public ServiceTicket create(ServiceTicket ticket) {
        ticket.setStatus(TicketStatus.RECIBIDO);
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        return repository.save(ticket);
    }

    @Override
    public ServiceTicket updateStatus(Long id, String status) {
        ServiceTicket ticket = getById(id);

        TicketStatus newStatus = TicketStatus.valueOf(status.toUpperCase());

        ticket.setStatus(newStatus);
        ticket.setUpdatedAt(LocalDateTime.now());

        return repository.save(ticket);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}