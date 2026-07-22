package com.example.AOPdemo1;

import com.example.AOPdemo1.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import java.util.Scanner;

@SpringBootApplication
@EnableAspectJAutoProxy
public class AoPdemo1Application implements CommandLineRunner {
	@Autowired
	VehicleService vehicleService;
	public static void main(String[] args) {
		SpringApplication.run(AoPdemo1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Enter 1 to start vehicle");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your operation");
		int op  = scanner.nextInt();
		switch (op)
		{
			case 1:
				vehicleService.start();
				break;
			case 2:
				vehicleService.stop("Check mail for details");
				break;
			case 3:
				vehicleService.metrics();
				break;
			case 4:
				vehicleService.problem();
				break;
			default:
				System.err.println("Invalid input");
		}
	}



}
