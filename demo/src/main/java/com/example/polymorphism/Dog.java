package com.example.polymorphism;

public class Dog extends AnimalSounds{
    @Override
    public void Sound() {
        System.out.println("The dog says: bow bow");
    }
    
    public void Sound(String angry){
        System.out.println("The dog says: growl growl");
        super.Sound();

    }
}