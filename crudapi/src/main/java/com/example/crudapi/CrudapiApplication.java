package com.example.crudapi;

import com.example.crudapi.model.Employee;
import com.example.crudapi.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudapiApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CrudapiApplication.class, args);
	}

	@Autowired
	private EmployeeRepository employeeRepository ;

	@Override
	public void run(String... args) throws Exception {

		Employee employee = new Employee() ;
		employee.setFirstName("Ramesh") ;
		employee.setLastName("Kumar");
		employee.setEmailId("ramesh@gmail.com");
		employeeRepository.save(employee) ;


		Employee employee1 = new Employee() ;
		employee1.setFirstName("John") ;
		employee1.setLastName("Parker");
		employee1.setEmailId("john@gmail.com");
		employeeRepository.save(employee1) ;

	}
}
