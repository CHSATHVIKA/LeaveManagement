package com.klu.leavemanagement.dto;

public class PayrollReportDto {

    private Long employeeId;
    private String employeeCode;
    private String employeeName;
    private String department;
    private double monthlySalary;
    private int totalWorkingDays;
    private int paidLeaveDays;
    private int unpaidLeaveDays;
    private double perDaySalary;
    private double deduction;
    private double netSalary;

    public PayrollReportDto() {}

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getMonthlySalary() { return monthlySalary; }
    public void setMonthlySalary(double monthlySalary) { this.monthlySalary = monthlySalary; }

    public int getTotalWorkingDays() { return totalWorkingDays; }
    public void setTotalWorkingDays(int totalWorkingDays) { this.totalWorkingDays = totalWorkingDays; }

    public int getPaidLeaveDays() { return paidLeaveDays; }
    public void setPaidLeaveDays(int paidLeaveDays) { this.paidLeaveDays = paidLeaveDays; }

    public int getUnpaidLeaveDays() { return unpaidLeaveDays; }
    public void setUnpaidLeaveDays(int unpaidLeaveDays) { this.unpaidLeaveDays = unpaidLeaveDays; }

    public double getPerDaySalary() { return perDaySalary; }
    public void setPerDaySalary(double perDaySalary) { this.perDaySalary = perDaySalary; }

    public double getDeduction() { return deduction; }
    public void setDeduction(double deduction) { this.deduction = deduction; }

    public double getNetSalary() { return netSalary; }
    public void setNetSalary(double netSalary) { this.netSalary = netSalary; }
}
