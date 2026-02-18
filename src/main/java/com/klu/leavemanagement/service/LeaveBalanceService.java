

package com.klu.leavemanagement.service;

import com.klu.leavemanagement.entity.Employee;
import com.klu.leavemanagement.entity.LeaveBalance;
import com.klu.leavemanagement.entity.LeaveType;
import com.klu.leavemanagement.Exception.ResourceNotFoundException;
import com.klu.leavemanagement.repository.EmployeeRepository;
import com.klu.leavemanagement.repository.LeaveBalanceRepository;
import com.klu.leavemanagement.repository.LeaveTypeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaveBalanceService {
    private final LeaveBalanceRepository repo;
    private final EmployeeRepository empRepo;
    private final LeaveTypeRepository typeRepo;

    public LeaveBalanceService(LeaveBalanceRepository repo, EmployeeRepository empRepo, LeaveTypeRepository typeRepo) {
        this.repo = repo;
        this.empRepo = empRepo;
        this.typeRepo = typeRepo;
    }

    public List<LeaveBalance> getBalancesByEmployee(Long empId) {
        return repo.findByEmployeeId(empId);
    }

    public List<LeaveBalance> getBalancesByEmployeeAndYear(Long empId, Integer year) {
        return repo.findByEmployeeId(empId).stream()
                .filter(b -> b.getYear().equals(year))
                .toList();
    }

    public void initializeBalances(Long empId) {
        Employee emp = empRepo.findById(empId).orElseThrow(() ->
                new ResourceNotFoundException("Employee not found"));

        List<LeaveType> leaveTypes = typeRepo.findAll();

        for (LeaveType lt : leaveTypes) {
            if (repo.findByEmployeeIdAndLeaveTypeIdAndYear(emp.getId(), lt.getId(), java.time.LocalDate.now().getYear()).isEmpty()) {
                LeaveBalance b = new LeaveBalance();
                b.setEmployee(emp);
                b.setLeaveType(lt);
                b.setYear(java.time.LocalDate.now().getYear());
                b.setTotalAllocated(lt.getMaxDaysPerYear());
                b.setTotalRemaining(lt.getMaxDaysPerYear());
                repo.save(b);
            }
        }
    }
}
