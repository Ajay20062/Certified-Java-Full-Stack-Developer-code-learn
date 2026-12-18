package l1;

public class Student {
    public String name;
    public int age;
    public static int nostudents = 0;

    public Student() {
        nostudents++;
        System.err.println("This is the " + nostudents + " object created from this class");
    }

    public void introduce(){
        System.err.println("Hai i am "+name+" and i am "+age+" years old");
    }

    public static void howmanystudents() {
        System.out.println("There are " + nostudents + " students ");
    }
}
