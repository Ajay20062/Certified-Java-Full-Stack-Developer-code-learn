package learningjava;

public class orange {
    public static void main(String[] args) {
        boolean human = false;
        if (!human) {
            System.out.println("Am a human");
        } else {
            System.out.println("Am not a human");
        }

        int number = 6;
        if ((number % 2 == 0) && (number % 3 == 0)){
            System.out.println(number + " is completely divisible by 2 and 3");
        }
        else{
            System.out.println(number + " is not completely divisible by 2 and 3");
        }

        /*
        * ! - not  is used to reverse the value of a boolean expression
        * && - and is used to combine two boolean expressions, both must be true for the result to be true
        * || - or is used to combine two boolean expressions, at least one must be true for the result to be true
        * ^ - exclusive or is used to combine two boolean expressions, only one must be true for the result to be true
         */
    }
}
