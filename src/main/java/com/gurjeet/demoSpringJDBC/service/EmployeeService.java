package com.gurjeet.demoSpringJDBC.service;

import com.gurjeet.demoSpringJDBC.model.Employee;
import com.gurjeet.demoSpringJDBC.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public EmployeeRepo getEmployeeRepo() {
        return employeeRepo;
    }

    public void setEmployeeRepo(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public void addEmployee(Employee e) {
        System.out.println("Inside addEmployee Method");
        employeeRepo.save(e);
    }

    public void findAllEmployees() {
        List<Employee> employeeList = employeeRepo.findAll();
        System.out.println(employeeList);
    }
}
