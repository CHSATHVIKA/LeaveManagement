package com.klu.leavemanagement.controller;

import com.klu.leavemanagement.entity.LeaveRequest;
import com.klu.leavemanagement.service.LeaveRequestService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {
    private final LeaveRequestService service;

    public LeaveRequestController(LeaveRequestService service) {
        this.service = service;
    }

    @GetMapping
    public List<LeaveRequest> getAll() {
        return service.getAllRequests();
    }

    @GetMapping("/employee/{empId}")
    public List<LeaveRequest> getByEmployee(@PathVariable Long empId) {
        return service.getRequestsByEmployee(empId);
    }

    @PostMapping
    public LeaveRequest submit(@RequestBody LeaveRequest req) {
        return service.submitRequest(req);
    }

    @PutMapping("/approve/{id}")
    public LeaveRequest approve(@PathVariable Long id) {
        return service.approveRequest(id);
    }

    @PutMapping("/reject/{id}")
    public LeaveRequest reject(@PathVariable Long id) {
        return service.rejectRequest(id);
    }

    @DeleteMapping("/{id}")
    public void cancel(@PathVariable Long id) {
        service.cancelRequest(id);
    }
}
