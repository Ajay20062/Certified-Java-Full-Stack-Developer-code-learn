package com.gsdc.oops;

public class Student{
    String name;
    int age;

    public Student() {
        System.out.println("Constructor with no parameters called");
        name = "noname";
        age = 1;
    }

    public Student(String iname) {
        System.out.println("Constructor with one string parameters called");
        name = iname;
        age = 1;
    }

    public Student(int iage) {
        System.out.println("Constructor with one integer parameters called");
        name = "noname";
        age = iage;
    }

    public Student(String iname, int iage) {
        System.out.println("Constructor with two parameters called");
        name = iname;
        age = iage;
    }

    public void introduce() {
        System.out.println("name is " + name + " and age is " + age);
    }
}