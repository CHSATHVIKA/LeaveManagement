package com.klu.leavemanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "leave_balances",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"employee_id", "leave_type_id", "year"}
    )
)
public class LeaveBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "leave_type_id", nullable = false)
    private LeaveType leaveType;

    @Column(nullable = false)
    private Integer year;

    @Column(name = "total_allocated", nullable = false)
    private Integer totalAllocated;

    @Column(name = "total_used")
    private Integer totalUsed = 0;

    @Column(name = "total_remaining", nullable = false)
    private Integer totalRemaining;

    public LeaveBalance() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public LeaveType getLeaveType() { return leaveType; }
    public void setLeaveType(LeaveType leaveType) { this.leaveType = leaveType; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Integer getTotalAllocated() { return totalAllocated; }
    public void setTotalAllocated(Integer totalAllocated) { this.totalAllocated = totalAllocated; }

    public Integer getTotalUsed() { return totalUsed; }
    public void setTotalUsed(Integer totalUsed) { this.totalUsed = totalUsed; }

    public Integer getTotalRemaining() { return totalRemaining; }
    public void setTotalRemaining(Integer totalRemaining) { this.totalRemaining = totalRemaining; }
}
