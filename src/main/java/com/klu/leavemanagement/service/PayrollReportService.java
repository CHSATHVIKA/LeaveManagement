package com.klu.leavemanagement.service;

import com.klu.leavemanagement.dto.PayrollReportDto;
import com.klu.leavemanagement.entity.Employee;
import com.klu.leavemanagement.entity.LeaveBalance;
import com.klu.leavemanagement.entity.LeaveType;
import com.klu.leavemanagement.repository.EmployeeRepository;
import com.klu.leavemanagement.repository.LeaveBalanceRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PayrollReportService {

    private final EmployeeRepository employeeRepo;
    private final LeaveBalanceRepository leaveBalanceRepo;

    public PayrollReportService(EmployeeRepository employeeRepo, LeaveBalanceRepository leaveBalanceRepo) {
        this.employeeRepo = employeeRepo;
        this.leaveBalanceRepo = leaveBalanceRepo;
    }

    // Annual payroll report
    public List<PayrollReportDto> generateAnnualReport(int year) {
        List<Employee> employees = employeeRepo.findAll();
        List<PayrollReportDto> reports = new ArrayList<>();

        for (Employee emp : employees) {
            PayrollReportDto dto = new PayrollReportDto();
            dto.setEmployeeId(emp.getId());
            dto.setEmployeeCode(emp.getEmployeeCode());
            dto.setEmployeeName(emp.getFirstName() + " " + emp.getLastName());
            dto.setDepartment(emp.getDepartment() != null ? emp.getDepartment().getName() : "");
            dto.setMonthlySalary(emp.getSalary());

            // Fetch leave balances for this employee for the year
            List<LeaveBalance> balances = leaveBalanceRepo.findByEmployeeAndYear(emp, year);

            int paidLeaves = 0;
            int unpaidLeaves = 0;

            for (LeaveBalance lb : balances) {
                if (lb.getLeaveType().getIsPaid()) {
                    paidLeaves += lb.getTotalUsed();
                } else {
                    unpaidLeaves += lb.getTotalUsed();
                }
            }

            int totalWorkingDays = 365; // Simplified
            dto.setTotalWorkingDays(totalWorkingDays);
            dto.setPaidLeaveDays(paidLeaves);
            dto.setUnpaidLeaveDays(unpaidLeaves);

            double perDaySalary = emp.getSalary() / totalWorkingDays;
            dto.setPerDaySalary(perDaySalary);

            double deduction = unpaidLeaves * perDaySalary;
            dto.setDeduction(deduction);

            double netSalary = emp.getSalary() - deduction;
            dto.setNetSalary(netSalary);

            reports.add(dto);
        }
        return reports;
    }

    // Monthly payroll report
    public List<PayrollReportDto> generateMonthlyReport(int month, int year) {
        List<Employee> employees = employeeRepo.findAll();
        List<PayrollReportDto> reports = new ArrayList<>();

        for (Employee emp : employees) {
            PayrollReportDto dto = new PayrollReportDto();
            dto.setEmployeeId(emp.getId());
            dto.setEmployeeCode(emp.getEmployeeCode());
            dto.setEmployeeName(emp.getFirstName() + " " + emp.getLastName());
            dto.setDepartment(emp.getDepartment() != null ? emp.getDepartment().getName() : "");
            dto.setMonthlySalary(emp.getSalary() / 12);

            // Fetch leave balances for this employee for the year
            List<LeaveBalance> balances = leaveBalanceRepo.findByEmployeeAndYear(emp, year);

            int paidLeaves = 0;
            int unpaidLeaves = 0;

            for (LeaveBalance lb : balances) {
                LeaveType lt = lb.getLeaveType();
                int usedLeaves = lb.getTotalUsed();
                if (lt.getIsPaid()) {
                    paidLeaves += usedLeaves;
                } else {
                    unpaidLeaves += usedLeaves;
                }
            }

            dto.setTotalWorkingDays(30); // simplified month
            dto.setPaidLeaveDays(paidLeaves);
            dto.setUnpaidLeaveDays(unpaidLeaves);

            double perDaySalary = dto.getMonthlySalary() / 30;
            dto.setPerDaySalary(perDaySalary);

            double deduction = unpaidLeaves * perDaySalary;
            dto.setDeduction(deduction);

            double netSalary = dto.getMonthlySalary() - deduction;
            dto.setNetSalary(netSalary);

            reports.add(dto);
        }
        return reports;
    }
}
