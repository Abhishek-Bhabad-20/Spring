package com.example.JPAdemo1;

import com.example.JPAdemo1.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class JpAdemo1Application implements CommandLineRunner {

	@Autowired
	UserService userService;

	public static void main(String[] args) {
		SpringApplication.run(JpAdemo1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		System.out.println("Enter 1 to add user");
		System.out.println("Enter 2 to fetch all user");
		System.out.println("Enter 3 to remove user");
		System.out.println("Enter 4 to update user");
		System.out.println("Enter 5 to fetch specific user");
		System.out.println("Enter 6 to fetch specific user by name");
        System.out.println("Enter 7 to fetch specific user by pattern");
		System.out.println("Enter 8 to fetch all user by JPQL");
		System.out.println("Enter 9 to fetch all userEmail by JPQL");
		System.out.println("Enter 10 to fetch User on basic of Name by JPQL");
		System.out.println("Enter 11 to fetch User on basic of id and name by JPQL");

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the operation to perform");
		int op = scanner.nextInt();

		switch (op){

			case 1:
				userService.addNewUser();
				break;
			case 2:
				userService.ShowAll();
				break;
			case 4:
				userService.updateById(3);
				break;
			case 3:
				userService.DeleteById(4);
				break;
			case 5:
				userService.FindById(1);
				break;
			case 6:
                System.out.println("Enter name : ");
                String name = scanner.next();
				userService.findUserOnBasisOfName(name);
				break;
            case 7:
                System.out.println("pattern like  : ");
                String pattern = scanner.next();
                userService.findByPattern(pattern);
                break;
			case 8:
				System.out.println("user all data");
				userService.findByJpql();
				break;
			case 9:
				System.out.println("user all UserEmail");
				userService.findAllUserMail();
				break;
			case 10:
				System.out.println("Enter name ");
				String uname = scanner.next();
				userService.findByName(uname);
				break;
			case 11:
				System.out.println("Enter mail");
				String mail = scanner.next();
				System.out.println("Enter id");
				int id = scanner.nextInt();
				userService.findByIdAndMail(mail,id);
				break;
			default:
				System.out.println("please select valid operation");

		}
	}
}
