package com.bank.model;

public abstract class Person {
private String name;
private int age;
private String  cnic;
private String email;
private String phoneNumber;
private String address;



public Person(String name,int age,String cnic,String email,String phoneNumber,String address){
    this.name=name;
    this.age=age;
    this.cnic=cnic;
    this.email=email;
    this.phoneNumber=phoneNumber;
    this.address=address;
}
//    public abstract void login();
public abstract void login();

    public abstract void logout();
public String getName(){
    return name;
}
public int getAge(){
    return age;
}
public String getCnic(){
    return cnic;
}
public String getEmail(){
    return email;
}
public String getPhoneNumber(){
    return phoneNumber;
}
public String getAddress(){
    return address;
}

}
