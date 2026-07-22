package com.example.JPAdemo1.Repo;

import com.example.JPAdemo1.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
// CURDRepository : save() , saveALL(), findById, findALL, deleteById, deleteAll
//JPARepository : inherites property from curdrepo add tow additional functionality : sorting and pagination

public interface UserRepo extends JpaRepository<User,Integer> {
    List<User> findByUserName(String UserName);

    List<User>findByUserNameLike(String pattern);

    //jpql Query
    @Query(value = "select u from User u",nativeQuery = false)
//    @Query(value = "select * from user_info",nativeQuery=true)  //sql query
    List<User>getAllUser();


    @Query(value = "select u.userMail from User u",nativeQuery = false)
//   @Query(value = "select user_email from user_info",nativeQuery = true)   //sql query
    List<String>getAllUserMail();

    //@Param - Bind method parameter with query parameter
    @Query("select u from User u where userName = :username")  //no space in between ":username"
    List<User> getUserByName(@Param("username") String uname);

    @Query("""
    select u from User u
    where u.userMail = :umail
    AND u.userId = :uid
    """)

    User getUserByEmailAndId(
            @Param("umail") String email,
            @Param("uid") int id
    );
}
