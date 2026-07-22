package com.example.oneToOneMapping.Service;

import com.example.oneToOneMapping.Entity.Customer;
import com.example.oneToOneMapping.Entity.Orders;
import com.example.oneToOneMapping.Entity.Profile;
import com.example.oneToOneMapping.Repo.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


@Service
public class CustomerService {
    @Autowired
    CustomerRepo customerRepo;

    public void addCustomer(){
        Profile profile = new Profile("156160205","Java");
        Customer customer = new Customer(profile,"Abhi@gmail.com","Abhi");
        customerRepo.save(customer); //save only profile save profile automatically
    }

    public void addCustomerOrders(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of Order ");
        int noOfOrder = sc.nextInt();
        List<Orders> orders = new ArrayList<>();
        for(int i = 0; i < noOfOrder; i++){
            System.out.println("Enter Product Name ");
            String pname = sc.next();
            System.out.println("Enter Product Price ");
            double price = sc.nextDouble();
            Orders order = new Orders(pname, price);
            orders.add(order);
        }

        Customer customer = new Customer("Abhi","a@gmail.com",orders);
        customerRepo.save(customer);
    }
}
