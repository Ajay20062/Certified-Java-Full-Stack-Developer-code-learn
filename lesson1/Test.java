package lesson1;

public class Test {
    public static void main(String[] args) {
        Person p = new Person("Stephen", 'm');
        p.print();

        p = new Student("Richards", 'm', "MS CS");
        p.print();

        p = new Employee("Dennis", 'm', "Programmer");
        p.print();
// object referance of super class calling a methord present in superclass and also overwritten in subclass
    }
}
