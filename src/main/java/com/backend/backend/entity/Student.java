package com.backend.backend.entity;

public class Student {
    private int id;
    private String name;
    private String email;

    //constructor
    Student(int cId,String cName,String cEmail){
        this.id=cId;
        this.name=cName;
        this.email=cEmail;
    }


    //getter
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }

    //setter
    public void setId(int id){
        this.id=id;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setEmail(String email){
        this.email=email;
    }
}
