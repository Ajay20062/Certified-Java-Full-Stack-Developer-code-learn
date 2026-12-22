package com.example.abstraction;

public abstract class Person {

    private String Name;
    private final String Gender;

    public Person(String nm, String Gen) {
        this.Name = nm;
        this.Gender = Gen;
    }

    public abstract void work();

    public void Office() {
    }

    @Override
    public String toString() {
        return "Name = " + this.Name + " :: Gender=" + this.Gender;
    }
    
    public void changeName(String newName) {
        this.Name = newName;
    }

    public void Exam() {
        // TODO Auto-generated method stub
    }
}