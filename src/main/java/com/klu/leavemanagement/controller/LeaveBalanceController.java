package com.klu.leavemanagement.controller;

import com.klu.leavemanagement.entity.LeaveBalance;
import com.klu.leavemanagement.service.LeaveBalanceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leave-balances")
public class LeaveBalanceController {
    private final LeaveBalanceService service;

    public LeaveBalanceController(LeaveBalanceService service) {
        this.service = service;
    }

    @GetMapping("/employee/{empId}")
    public List<LeaveBalance> getByEmployee(@PathVariable Long empId) {
        return service.getBalancesByEmployee(empId);
    }

    @GetMapping("/employee/{empId}/year/{year}")
    public List<LeaveBalance> getByEmployeeAndYear(@PathVariable Long empId, @PathVariable Integer year) {
        return service.getBalancesByEmployeeAndYear(empId, year);
    }

    @PostMapping("/initialize/{empId}")
    public void initialize(@PathVariable Long empId) {
        service.initializeBalances(empId);
    }
}
