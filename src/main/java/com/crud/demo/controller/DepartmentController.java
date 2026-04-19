package com.crud.demo.controller;

import com.crud.demo.entity.Department;
import com.crud.demo.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // POST /departments
    // throws 400 if any field is blank (@Valid triggers it)
    @PostMapping("/departments")
    public ResponseEntity<Department> saveDepartment(@Valid @RequestBody Department department) {
        return ResponseEntity.status(201).body(departmentService.saveDepartment(department));
    }

    // GET /departments
    // returns [] if empty — not an error
    @GetMapping("/departments")
    public ResponseEntity<List<Department>> fetchDepartmentList() {
        return ResponseEntity.ok(departmentService.fetchDepartmentList());
    }

    // GET /departments/{id}
    // throws 404 if id doesn't exist
    @GetMapping("/departments/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    // PUT /departments/{id}
    // throws 404 if id doesn't exist
    @PutMapping("/departments/{id}")
    public ResponseEntity<Department> updateDepartment(
            @RequestBody Department department,
            @PathVariable("id") Long departmentId) {
        return ResponseEntity.ok(departmentService.updateDepartment(department, departmentId));
    }

    // DELETE /departments/{id}
    // throws 404 if id doesn't exist
    @DeleteMapping("/departments/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable("id") Long departmentId) {
        departmentService.deleteDepartmentById(departmentId);
        return ResponseEntity.ok("Department deleted successfully");
    }
}