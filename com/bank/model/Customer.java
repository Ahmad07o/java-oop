package com.bank.model;
import com.bank.interfaces.Loginable;

public class Customer extends Person implements Loginable {

private String customerId;

public Customer(String name,
                int age,
                String cnic,
                String email,
                String phoneNumber,
                String address,String customerId){

    super(name, age, cnic, email, phoneNumber, address);
    this.customerId=customerId;
}

public String getCustomerId(){
    return customerId;
}
    @Override
    public void logout() {
        System.out.println("Customer logout");
    }
    @Override
    public void login() {
        System.out.println("Customer login");


    }
}

