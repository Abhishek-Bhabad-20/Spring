package com.example.SpringBootDemo.Beans;

import lombok.*;

@Getter @Setter
@ToString
@Data   //See Also:  //Getter,
//Setter,
//RequiredArgsConstructor,
//ToString,
//EqualsAndHashCode,
//Value

@AllArgsConstructor
@NoArgsConstructor

public class Employee {


    private int empid;
    private String empName;
    private String empDepartment;


}
