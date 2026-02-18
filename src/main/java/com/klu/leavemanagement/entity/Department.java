package com.klu.leavemanagement.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="department")
public class Department {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	 @Column(nullable = false, unique = true, length = 100) 
	    private String name; 
	 
	    @Column(length = 255) 
	    private String description; 
	 
	    @Column(name = "created_at", updatable = false) 
	    private LocalDateTime createdAt; 
	 
	    @Column(name = "updated_at") 
	    private LocalDateTime updatedAt;
	    
	    // Getters and Setters 
	    public Long getId() { return id; } 
	    public void setId(Long id) { this.id = id; } 
	    public String getName() { return name; } 
	    public void setName(String name) { this.name = name; } 
	    public String getDescription() { return description; } 
	    public void setDescription(String desc) { 
	        this.description = desc; 
	    } 
	    public LocalDateTime getCreatedAt() { return createdAt; } 
	    public void setCreatedAt(LocalDateTime t) { this.createdAt = t; } 
	    public LocalDateTime getUpdatedAt() { return updatedAt; } 
	    public void setUpdatedAt(LocalDateTime t) { this.updatedAt = t; } 
	 
	    @PrePersist 
	    protected void onCreate() { 
	        this.createdAt = LocalDateTime.now(); 
	        this.updatedAt = LocalDateTime.now(); 
	    } 
	    
	    @PreUpdate 
	    protected void onUpdate() { 
	        this.updatedAt = LocalDateTime.now(); 
	} 
 
}
