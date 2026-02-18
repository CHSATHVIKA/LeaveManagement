package com.klu.leavemanagement.service;

import com.klu.leavemanagement.entity.Employee;
import com.klu.leavemanagement.Exception.ResourceNotFoundException;
import com.klu.leavemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Employee not found with id: " + id));
    }

    public List<Employee> getEmployeesByDepartment(Long deptId) {
        return repo.findByDepartmentId(deptId);
    }

    public Employee createEmployee(Employee emp) {
        return repo.save(emp);
    }

    public Employee updateEmployee(Long id, Employee details) {
        Employee emp = getEmployeeById(id);
        emp.setFirstName(details.getFirstName());
        emp.setLastName(details.getLastName());
        emp.setEmail(details.getEmail());
        emp.setPhone(details.getPhone());
        emp.setDesignation(details.getDesignation());
        emp.setSalary(details.getSalary());
        emp.setDepartment(details.getDepartment());
        return repo.save(emp);
    }

    public void deactivateEmployee(Long id) {
        Employee emp = getEmployeeById(id);
        emp.setIsActive(false);
        repo.save(emp);
    }
}
