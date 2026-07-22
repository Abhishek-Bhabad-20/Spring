package com.example.oneToOneMapping;

import com.example.oneToOneMapping.Service.CustomerService;
import com.example.oneToOneMapping.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class MappingApplication implements CommandLineRunner {

    @Autowired
	CustomerService customerService;

	@Autowired
	StudentService studentService;

	public static void main(String[] args) {
		SpringApplication.run(MappingApplication.class, args);}

	@Override
	public void run(String... args) throws Exception {

		System.out.println("Enter 1 to oneToOneMapping");
		System.out.println("Enter 2 to oneToManyMapping");
		System.out.println("Enter 3 to ManyToManyMapping");

		Scanner sc = new Scanner(System.in);
		int op =  sc.nextInt();

		switch(op){
			case 1:
				customerService.addCustomer();
				break;
			case 2:
				customerService.addCustomerOrders();
				break;
				case 3:
					studentService.addStudent();
					break;
			default:
				System.out.println("Invalid input");
				break;
		}
	}
}
