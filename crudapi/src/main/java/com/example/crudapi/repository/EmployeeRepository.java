package com.example.crudapi.repository;

import com.example.crudapi.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    //all crud databases methods



}
