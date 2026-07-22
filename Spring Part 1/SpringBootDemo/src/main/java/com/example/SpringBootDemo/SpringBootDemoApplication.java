package com.example.SpringBootDemo;

import com.example.SpringBootDemo.Beans.Employee;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication  // @Cofiguration + @ComponentScan + @EnableAutoConfiguration
// Main method runs -- > spring boot start -- > component scanning begins -- > bean is created
// -- > auto configuration applied -- > application is ready
public class SpringBootDemoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Employee e = new Employee();
		e.setEmpid(1);
		e.setEmpName("Abhi");
		e.setEmpDepartment("IT");
		System.out.println(e.toString());

		Employee e1 = new Employee(2,"Sarvi","IT");
		System.out.println(e1.toString());

	}
}
