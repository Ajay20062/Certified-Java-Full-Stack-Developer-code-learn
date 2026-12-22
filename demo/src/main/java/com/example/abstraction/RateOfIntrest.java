package com.example.abstraction;

abstract class Loan{
    abstract int Interest();
}

class AB extends Loan{
    @Override
    int Interest(){
        return 10;
    }
}

class BOB extends Loan{
    @Override
    int Interest(){
        return 15;
    }
}

class IDBC extends Loan{
    @Override
    int Interest(){
        return 5;
    }
}

class SBI extends Loan{
    @Override
    int Interest(){
        return 7;
    }
}



public class RateOfIntrest {
    public static void main(String args[]) {
        Loan loan;

        loan = new AB();
        System.out.println("\nRate of Interest Andhra Bank is: \n" + loan.Interest() + " %");

        loan = new BOB();
        System.out.println("\nRate of Interest Bank of Baroda is : \n" + loan.Interest() + " %");

        loan = new IDBC();
        System.out.println("\nRate of Interest IDBC Bank is : \n" + loan.Interest() + " %");

        loan = new SBI();
        System.out.println("\nRate of Interest State Bank of India is : \n" + loan.Interest() + " %");
    }
}