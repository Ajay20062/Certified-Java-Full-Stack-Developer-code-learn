package methords.methords.src;

public class tutorials {
    public static void main(String[] args) {
        int number = 25;
        System.out.println("Before calling display method number=" + number);
        display(number);
        System.out.println("After calling display method number=" + number);
        int[] value = { 125, 635 };
        System.out.println("Before calling displayArray method first element of value Array =" + value[0]);
        displayArray(value);
        System.out.println("After displayArray method first element of value Array =" + value[0]);
        int[] marks = {22, 66, 33, 99, 88, 77};
        for (int n : marks) {
            System.out.print(n + " ");
        }

        int[] revmarks = reverseArray(marks);
        System.out.println("Reversed array:");
        for (int mark : revmarks) {
            System.out.print(mark + " ");
        }
    }
    public static void display(int num) {
        System.out.println("Inside display method number=" + num);
        num = 100;
        System.out.println("Inside display method num = " + num);
    }
    public static void displayArray(int[] values) {
        System.out.println("Inside displayArray method values[0]=" + values[0]);
    }

    public static int[] reverseArray(int[] input){
        int[] result = new int[input.length];
        for(int i = 0,j = input.length - 1; i < input.length; i++,j--){
            result[j] = input[i];
        } 
        return result;
    }
}
