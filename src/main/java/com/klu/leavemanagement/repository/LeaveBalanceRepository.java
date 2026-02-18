package com.klu.leavemanagement.repository;

import com.klu.leavemanagement.entity.Employee;
import com.klu.leavemanagement.entity.LeaveBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Long> {
    List<LeaveBalance> findByEmployeeId(Long employeeId);
    Optional<LeaveBalance> findByEmployeeIdAndLeaveTypeIdAndYear(Long empId, Long leaveTypeId, Integer year);
	List<LeaveBalance> findByEmployeeAndYear(Employee emp, int year);
}
