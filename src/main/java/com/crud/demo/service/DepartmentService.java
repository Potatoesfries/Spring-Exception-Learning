package com.crud.demo.service;

import java.util.List;

import com.crud.demo.entity.Department;

public interface DepartmentService {

    Department saveDepartment(Department department);

    List<Department> fetchDepartmentList();

    Department getDepartmentById(Long departmentId);

    Department updateDepartment(Department department, Long DepartmentId);

    void deleteDepartmentById(Long DepartmentId);
}
