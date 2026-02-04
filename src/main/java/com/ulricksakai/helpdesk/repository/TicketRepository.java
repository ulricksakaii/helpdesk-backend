package com.ulricksakai.helpdesk.repository;

import com.ulricksakai.helpdesk.model.Ticket;
import com.ulricksakai.helpdesk.model.User;
import com.ulricksakai.helpdesk.model.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByCreatedBy(User user);

    List<Ticket> findByStatus(TicketStatus status);
}
