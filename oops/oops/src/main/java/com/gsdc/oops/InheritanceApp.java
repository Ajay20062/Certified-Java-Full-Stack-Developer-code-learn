package com.gsdc.oops;

class Product{
    
    // Attributes(states)
    int pid;
    String name;
    int price;

    //Constructor
    public Product() {
        System.out.println(">> Product Object Constructor");
    }

    // Methods (Behavior)
    // to write

    void setProductDetails(int pid, String name, int price){
        this.pid = pid;
        this.name = name;
        this.price = price;
    }
    
}

public class InheritanceApp {
    
    //main is executed by JVM when my program will run!!
    public static void main(String[] args) {
        
    }
}
