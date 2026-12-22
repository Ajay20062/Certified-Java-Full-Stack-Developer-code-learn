package com.example.abstraction;

public class Employee extends Person{

    private final int EmpId;

    public Employee(String Employeename, String Gen, int EmployeeID){
        super(Employeename,Gen);
        this.EmpId = EmployeeID;
    }

    @Override
    public void Office(){
        if(EmpId==0){
            System.out.println("Employee Logged Out");
        }
        else{
            System.out.println("Employee Logged In");
        }
    }

    public static void main(String[] args) {
        Person employee = new Employee("Pavithra", "Female", 1094826);

        employee.Office();
        employee.changeName("Pavithra Tripathy");
        System.out.println(employee.toString());
    }

    @Override
    public void work() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
