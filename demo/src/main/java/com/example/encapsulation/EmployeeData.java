package com.example.encapsulation;

public class EmployeeData {
    // how to implement Encapsulation(data Hiding ):

    //1. private data variables: so that these vars can not accessed directly from outside the class

    // private data variables
    private int ssn;// social security number
    private String empName;
    private int empAge;

    public static void main(String[] args) {

        EmployeeData emp = new EmployeeData();
        emp.setEmpName("Tom Peter");
        emp.setEmpAge(25);
        emp.setSsn(123456);
        System.out.println("Employee Name is: "+ emp.getEmpName());
        System.out.println("Employee Age is: "+ emp.getEmpAge());
        System.out.println("Employee SSN is: "+ emp.getSsn());

    }

    // 2. getter and setter methords: to set and ge the values for he fields

    public int getSsn() {
        return ssn;
    }

    public void setSsn(int ssn) {
        this.ssn = ssn;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getEmpAge() {
        return empAge;
    }

    public void setEmpAge(int empAge) {
        this.empAge = empAge;
    }

}
