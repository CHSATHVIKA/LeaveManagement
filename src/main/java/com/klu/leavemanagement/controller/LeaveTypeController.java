package com.klu.leavemanagement.controller;

import com.klu.leavemanagement.entity.LeaveType;
import com.klu.leavemanagement.service.LeaveTypeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leave-types")
public class LeaveTypeController {
    private final LeaveTypeService service;

    public LeaveTypeController(LeaveTypeService service) {
        this.service = service;
    }

    @GetMapping
    public List<LeaveType> getAll() {
        return service.getAllLeaveTypes();
    }

    @GetMapping("/{id}")
    public LeaveType getById(@PathVariable Long id) {
        return service.getLeaveTypeById(id);
    }

    @PostMapping
    public LeaveType create(@RequestBody LeaveType lt) {
        return service.createLeaveType(lt);
    }

    @PutMapping("/{id}")
    public LeaveType update(@PathVariable Long id, @RequestBody LeaveType lt) {
        return service.updateLeaveType(id, lt);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteLeaveType(id);
    }
}
