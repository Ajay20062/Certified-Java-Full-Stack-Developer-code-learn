package learningjava;

import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Scanner input = new Scanner(System.in);
        int no;
        System.out.print("Enter your age: ");
        no = input.nextInt();
        System.out.println("OK You are " + no + " years old.");

        System.out.println("Enter your average: ");

        double average = input.nextDouble();
        System.out.println("OK Your average is: " + average);
        input.close();

        // define data types
        int age;
        age = 24;
        System.out.println("My age is: " + age);
        double myaverage = 85.5;
        System.out.println("My average is: " + myaverage);
        char sex = 'm';
        System.out.println("My sex is: " + sex);

        // excape sequence
        String message;
        message = "This is an \"important\" message.";
        System.out.println(message);
        System.out.println("what is happening?\n whats up");
        /*
         * \t - tab
         * \n - new line
         * \r - carriage return
         * \b - backspace
         * \f - form feed
         * \' - single quote
         * \" - double quote
         */

        // Single line comment
        /*
        * Multi line comment
        */

        /*
            * comparation operators in java
            * == - equal to
            * != - not equal to
            * > - greater than
            * < - less than
            * >= - greater than or equal to
            * <= - less than or equal to
         */

        /* 
            increment and decrement operators
            * ++ - increment operator
            * -- - decrement operator
            * 
            * difference between pre and post increment/decrement operators
            * pre increment/decrement operators - first increment/decrement then use the value
            * post increment/decrement operators - first use the value then increment/decrement
         */
    }
}
