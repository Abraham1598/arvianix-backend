package com.arvianix.backend.service;

import com.arvianix.backend.model.entity.ServiceTicket;

import java.util.List;

public interface ServiceTicketService {

    List<ServiceTicket> getAll();

    ServiceTicket getById(Long id);

    ServiceTicket create(ServiceTicket ticket);

    ServiceTicket updateStatus(Long id, String status);

    void delete(Long id);
}