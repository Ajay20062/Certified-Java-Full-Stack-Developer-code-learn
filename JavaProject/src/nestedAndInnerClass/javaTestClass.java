package nestedAndInnerClass;

public class javaTestClass {
    public static void main(String[] args) {
        Animal animalObj = new Animal();
        Animal.Dog dogObj = animalObj.new Dog();
        System.out.println("Number of legs of dog is " + dogObj.legs);
        dogObj.makeSound();
    }
}

class Animal{
    class Dog{
        int legs = 4;
        void makeSound(){
            System.out.println("bark bark");
        }
    }
}
