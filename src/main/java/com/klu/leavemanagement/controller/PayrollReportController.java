package com.klu.leavemanagement.controller;

import com.klu.leavemanagement.dto.PayrollReportDto;
import com.klu.leavemanagement.service.PayrollReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
public class PayrollReportController {

    private final PayrollReportService payrollService;

    public PayrollReportController(PayrollReportService payrollService) {
        this.payrollService = payrollService;
    }

    // Annual payroll report
    @GetMapping("/report/year/{year}")
    public List<PayrollReportDto> getAnnualReport(@PathVariable int year) {
        return payrollService.generateAnnualReport(year);
    }

    // Monthly payroll report
    @GetMapping("/report/{month}/{year}")
    public List<PayrollReportDto> getMonthlyReport(@PathVariable int month,
                                                   @PathVariable int year) {
        return payrollService.generateMonthlyReport(month, year);
    }
}
