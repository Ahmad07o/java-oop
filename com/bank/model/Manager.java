package com.bank.model;

public class Manager extends Employee{
    private String department;

    public Manager(String name,
                   int age,
                   String cnic,
                   String email,
                   String phoneNumber,
                   String address,
                   String employeeId,
                   double salary,
                   String designation,
                   String department) {

        super(name, age, cnic, email, phoneNumber, address,
                employeeId, salary, designation);

        this.department = department;
    }
    public String getDepartment() {
        return department;
    }
}
