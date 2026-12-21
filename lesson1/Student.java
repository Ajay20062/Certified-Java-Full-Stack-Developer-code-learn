package lesson1;

public class Student extends Person{
    private final String course;

    public Student(String name,char gender,String course){
        super(name,gender);
        this.course = course;
    }
    
    @Override
    public void print(){
        super.print();
        System.out.println(this.course);
    }
}
