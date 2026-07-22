package com.example.JPAdemo1.Service;

import com.example.JPAdemo1.Entities.User;
import com.example.JPAdemo1.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.print.attribute.standard.RequestingUserName;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Service
public class UserService {

    @Autowired
   UserRepo userRepo;


    public void addNewUser(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter user name");
        String UserName = sc.next();
        System.out.println("Enter User Email");
        String UserMail = sc.next();

        User user = new User();
        user.setUserName(UserName);
        user.setUserMail(UserMail);

        try {
            userRepo.save(user);
            System.out.println("New user add successfully");
        }
        catch (Exception e){
            System.out.println("failed");
        }

    }

    public void ShowAll(){
        List<User> users = userRepo.findAll();

        if(users.isEmpty()){
            System.out.println("No users found");
        }
        else{

            System.out.println("----- USER DETAILS -----");

            for(User user : users){

                System.out.println("User ID      : " + user.getUserId());
                System.out.println("User Name    : " + user.getUserName());
                System.out.println("User Email   : " + user.getUserMail());

                System.out.println("----------------------------");
            }
        }
        System.out.println(userRepo.findAll());

    }

    public void FindById(int id){
        User user = null;
        Optional<User> optional = userRepo.findById(id);
        if(optional.isPresent()){
            user = optional.get();
            System.out.println("UserEmail : " +user.getUserMail() );
            System.out.println("Username : " + user.getUserName());
        }
        else{
            System.out.println("No user present for Id :" +id);

        }
    }

    public void updateById(int id){
        Optional<User> optional = userRepo.findById(id);
        if(optional.isPresent()) {
            User user = optional.get();
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter new user name");
            String UserName = sc.next();
            System.out.println("Enter new User Email");
            String UserMail = sc.next();
            user.setUserName(UserName);
            user.setUserMail(UserMail);
            userRepo.save(user);

            System.out.println("Updated user");
            System.out.println(user.toString());
        }
        else{
            System.out.println("No user present for Id :" +id);
        }
    }
    public void DeleteById(int id){
        Optional<User> optional = userRepo.findById(id);
        if(optional.isPresent()) {
            userRepo.deleteById(1);
            System.out.println("User deleted successfully");
        }
        else{
            System.out.println("No user present for Id :" +id);
        }
    }
    public void findUserOnBasisOfName(String name){
        List<User>userList = userRepo.findByUserName(name);
        if(!userList.isEmpty()){
            for(User user : userList){
                System.out.println("userName : "+user.getUserName());
                System.out.println("userMail : "+user.getUserMail());
            }
        }
        else{
            System.out.println("User is not found");
        }
    }

    public void findByPattern(String pattern){
        List<User>userList = userRepo.findByUserNameLike(pattern);
        if(!userList.isEmpty()){
            for(User user : userList){
                System.out.println("userName : "+user.getUserName());
                System.out.println("userMail : "+user.getUserMail());
            }
        }
        else{
            System.out.println("User is not found by this pattern");
        }
    }

    public void  findByJpql() {
        List<User> userList = userRepo.getAllUser();
        if (!userList.isEmpty()) {
            for (User user : userList) {
                System.out.println("---------------------------------");
                System.out.println("userName : " + user.getUserName());
                System.out.println("userMail : " + user.getUserMail());
                System.out.println("---------------------------------");
            }
        } else {
            System.out.println("empty database");
        }
    }

    public void  findAllUserMail(){
        List<String>mailList = userRepo.getAllUserMail();
        if(!mailList.isEmpty()){
            System.out.println(mailList);
        }
        else{
            System.out.println("empty database");
        }
    }

    public void  findByName(String name) {
        List<User> userList = userRepo.getUserByName(name);
        if (!userList.isEmpty()) {
            for (User user : userList) {
                System.out.println("---------------------------------");
                System.out.println("userName : " + user.getUserName());
                System.out.println("userMail : " + user.getUserMail());
                System.out.println("---------------------------------");
            }
        } else {
            System.out.println("no user found");
        }
    }

    public void  findByIdAndMail(String mail,int id ) {
        User user = userRepo.getUserByEmailAndId(mail,id);
        if (user!=null) {
            System.out.println(user.toString());
        } else {
            System.out.println("no user found");
        }
    }
}
