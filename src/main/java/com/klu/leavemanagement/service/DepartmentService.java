package com.klu.leavemanagement.service;

import com.klu.leavemanagement.entity.Department;
import com.klu.leavemanagement.Exception.ResourceNotFoundException;
import com.klu.leavemanagement.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }

    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    public Department getDepartmentById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Department not found with id: " + id));
    }

    public Department createDepartment(Department dept) {
        return repo.save(dept);
    }

    public Department updateDepartment(Long id, Department details) {
        Department dept = getDepartmentById(id);
        dept.setName(details.getName());
        dept.setDescription(details.getDescription());
        return repo.save(dept);
    }

    public void deleteDepartment(Long id) {
        Department dept = getDepartmentById(id);
        repo.delete(dept);
    }
}
