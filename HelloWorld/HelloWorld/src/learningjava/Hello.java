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

    }
}
