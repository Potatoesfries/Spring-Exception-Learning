package com.crud.demo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.crud.demo.entity.Department;

@Repository
public interface DepartmentRepository extends CrudRepository<Department, Long> {

}
