

package com.klu.leavemanagement.service;

import com.klu.leavemanagement.entity.LeaveBalance;
import com.klu.leavemanagement.entity.LeaveRequest;
import com.klu.leavemanagement.entity.Status;
import com.klu.leavemanagement.Exception.ResourceNotFoundException;
import com.klu.leavemanagement.repository.LeaveBalanceRepository;
import com.klu.leavemanagement.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaveRequestService {
    private final LeaveRequestRepository repo;
    private final LeaveBalanceRepository balanceRepo;

    public LeaveRequestService(LeaveRequestRepository repo, LeaveBalanceRepository balanceRepo) {
        this.repo = repo;
        this.balanceRepo = balanceRepo;
    }

    public List<LeaveRequest> getAllRequests() {
        return repo.findAll();
    }

    public List<LeaveRequest> getRequestsByEmployee(Long empId) {
        return repo.findByEmployeeId(empId);
    }

    public LeaveRequest submitRequest(LeaveRequest request) {
        return repo.save(request);
    }

    public LeaveRequest approveRequest(Long id) {
        LeaveRequest req = repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Leave request not found with id: " + id));

        if (req.getStatus() != Status.PENDING)
            throw new RuntimeException("Cannot approve non-pending request");

        // Deduct balance if paid leave
        LeaveBalance balance = balanceRepo
                .findByEmployeeIdAndLeaveTypeIdAndYear(req.getEmployee().getId(), req.getLeaveType().getId(), req.getStartDate().getYear())
                .orElseThrow(() -> new RuntimeException("Leave balance not found"));

        if (req.getLeaveType().getIsPaid()) {
            if (balance.getTotalRemaining() < req.getTotalDays())
                throw new RuntimeException("Not enough leave balance");
            balance.setTotalUsed(balance.getTotalUsed() + req.getTotalDays());
            balance.setTotalRemaining(balance.getTotalAllocated() - balance.getTotalUsed());
            balanceRepo.save(balance);
        }

        req.setStatus(Status.APPROVED);
        return repo.save(req);
    }

    public LeaveRequest rejectRequest(Long id) {
        LeaveRequest req = repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Leave request not found with id: " + id));

        req.setStatus(Status.REJECTED);
        return repo.save(req);
    }

    public void cancelRequest(Long id) {
        repo.deleteById(id);
    }
}
