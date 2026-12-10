package learningjava;

public class Tutorialmethord {
    public static void main(String[] args) {
        display("Anil",22.36,22,33,55);
        int n1 = 10, n2 = 20,maximum;
        maximum = max(n1, n2);
        System.out.println("Maximum value is: " + maximum);
        System.out.println("Maximum value is: " + max(100, 200));

        displayName("Anil", 5);

    }

    /*
     * modifier return value type method name(parameters){
     * methord body
     * }
     * 
     */

    public static void displayName(String name, int number){
        for (int counter = 1; counter <= number; counter++) {
            System.out.println(name);
            
        }
    }

    public static void display(String name, double avg,int... numbers) {
        System.out.println("Hello World");
        System.err.println(name);
        System.err.println(avg);
        if(numbers.length == 0){
            System.out.println("No parameters");
        }
        else{
            for(int num: numbers){
                System.out.println(num);
            }
        }
    }
    public static int max(int num1, int num2) {
        int result;
        if (num1 > num2) {
            result = num1;
        } 
        else if (num1 < num2) {
            result = num2;
        } else {
            result = num1;
        }
        return result;
    }
}