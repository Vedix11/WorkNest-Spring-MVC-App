package com.worknest.model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Set;
import java.util.List;

@Entity
@Table(name = "users") // Changed back from "employees"
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    
    
    @ManyToMany(mappedBy = "assignedUsers") // 'mappedBy' points to the field in the Task class
    private Set<Task> tasks; // Changed from List to Set

    public enum Role {
        ADMIN,
        USER // Changed back from EMPLOYEE
    }

    // --- Getters and Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    
    public Set<Task> getTasks() {
        return tasks;
    }

    public void setTasks(Set<Task> tasks) {
        this.tasks = tasks;
    }
}