package com.worknest.model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "tasks")
public class Task implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String title;
    
    @Lob
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date startDate;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date dueDate;
    
    @Lob
    private String comments;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false) // Changed back from employee_id
    private User assignedTo; // Changed back from Employee

    public enum Status {
        PENDING,
        IN_PROGRESS,
        COMPLETED
    }

    // --- Getters and Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    public User getAssignedTo() { return assignedTo; } // Changed back from Employee
    public void setAssignedTo(User assignedTo) { this.assignedTo = assignedTo; } // Changed back from Employee
}