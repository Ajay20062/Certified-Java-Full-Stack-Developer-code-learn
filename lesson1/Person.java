package lesson1;

public class Person {
    private final String name;
    private final char gender;

    public Person(String name, char gender){
        this.name = name;
        this.gender = gender;
    }

    public void print(){
        System.out.println(this.name);
        System.out.println(this.gender);
    }
}
