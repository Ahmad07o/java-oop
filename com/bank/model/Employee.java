package com.bank.model;

import com.bank.interfaces.Loginable;

public class Employee extends Person  {

    private String employeeId;
    private double salary;
    private String designation;


     Employee(String name,
              int age,
              String cnic,
              String email,
              String phoneNumber,
              String address,String employeeId,double salary,String designation){
         super(name, age, cnic, email, phoneNumber, address);

         this.employeeId=employeeId;
         this.salary=salary;
         this.designation=designation;
     }



    @Override
    public void login() {
        System.out.println("Log in");
    }

    @Override
    public void logout() {
        System.out.println("logout");
    }
}
