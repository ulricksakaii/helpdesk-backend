package com.ulricksakai.helpdesk.model;

import com.ulricksakai.helpdesk.model.enums.TicketStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketStatus status;

    @ManyToOne
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected Ticket() {}

    public Ticket(String title, String description, User createdBy) {
        this.title = title;
        this.description = description;
        this.createdBy = createdBy;
        this.status = TicketStatus.OPEN;
        this.createdAt = LocalDateTime.now();
    }

    // Getters & Setters
    
    public Long getId() { 
    	return id; 
    }
    public String getTitle() {
    	return title; 
    }
    public String getDescription() {
    	return description; 
    }
    public TicketStatus getStatus() { 
    	return status; 
    }
    public User getCreatedBy() { 
    	return createdBy; 
    }
    public User getAssignedTo() { 
    	return assignedTo; 
    }
    public LocalDateTime getCreatedAt() {
    	return createdAt; 
    }

    public void assignTo(User user) {
        this.assignedTo = user;
    }

    public void updateStatus(TicketStatus status) {
        this.status = status;
    }
}
