package com.ulricksakai.helpdesk.model;

import com.ulricksakai.helpdesk.model.enums.ticketStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ticketStatus status;

    @ManyToOne
    @JoinColumn(name = "created_by", nullable = false)
    private user createdBy;

    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private user assignedTo;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected ticket() {}

    public ticket(String title, String description, user createdBy) {
        this.title = title;
        this.description = description;
        this.createdBy = createdBy;
        this.status = ticketStatus.OPEN;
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
    public ticketStatus getStatus() { 
    	return status; 
    }
    public user getCreatedBy() { 
    	return createdBy; 
    }
    public user getAssignedTo() { 
    	return assignedTo; 
    }
    public LocalDateTime getCreatedAt() {
    	return createdAt; 
    }

    public void assignTo(user user) {
        this.assignedTo = user;
    }

    public void updateStatus(ticketStatus status) {
        this.status = status;
    }
}
