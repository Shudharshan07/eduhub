package com.example.demo;

public class Student {
    private int id;
    private String firstname;
    private String lastname;

    public Student(){

    }

    public Student(int id, String firstname, String lastname){
        this.id=id;
        this.firstname=firstname;
        this.lastname=lastname;
    }

    public int print(){
        return id;
    }
}
