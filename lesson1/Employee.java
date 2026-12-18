package lesson1;

public class Employee extends Person{
    private final String job;

    public Employee(String name,char gender, String job){
        super(name, gender);
        this.job = job;
    }

    @Override
    public void print() {
        super.print();
        System.out.println(this.job);
    }

    
}
