package com.klu.leavemanagement.service;

import com.klu.leavemanagement.entity.LeaveType;
import com.klu.leavemanagement.Exception.ResourceNotFoundException;
import com.klu.leavemanagement.repository.LeaveTypeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaveTypeService {
    private final LeaveTypeRepository repo;

    public LeaveTypeService(LeaveTypeRepository repo) {
        this.repo = repo;
    }

    public List<LeaveType> getAllLeaveTypes() {
        return repo.findAll();
    }

    public LeaveType getLeaveTypeById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Leave type not found with id: " + id));
    }

    public LeaveType createLeaveType(LeaveType leaveType) {
        return repo.save(leaveType);
    }

    public LeaveType updateLeaveType(Long id, LeaveType details) {
        LeaveType leaveType = getLeaveTypeById(id);
        leaveType.setName(details.getName());
        leaveType.setDescription(details.getDescription());
        leaveType.setMaxDaysPerYear(details.getMaxDaysPerYear());
        leaveType.setIsPaid(details.getIsPaid());
        return repo.save(leaveType);
    }

    public void deleteLeaveType(Long id) {
        LeaveType leaveType = getLeaveTypeById(id);
        repo.delete(leaveType);
    }
}
