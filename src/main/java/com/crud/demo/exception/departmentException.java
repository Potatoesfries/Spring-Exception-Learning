package com.crud.demo.exception;

public class departmentException extends RuntimeException{
    public departmentException(Long id){
        super("DepartmentNotfound with id: " + id);
    }
}
