package com.gurjeet.demoSpringJDBC;

import com.gurjeet.demoSpringJDBC.model.Employee;
import com.gurjeet.demoSpringJDBC.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoSpringJdbcApplication {

	public static void main(String[] args) {
	ApplicationContext context = SpringApplication.run(DemoSpringJdbcApplication.class, args);

	Employee e = context.getBean(Employee.class);
	e.setEid(23);
	e.setEname("Daniel");
	e.setEsalary("10 LPA");
	e.setEdepartment("IT");

		EmployeeService employeeService = context.getBean(EmployeeService.class);

		//employeeService.addEmployee(e);

		employeeService.findAllEmployees();

	}
}
