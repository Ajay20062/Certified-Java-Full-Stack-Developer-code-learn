package learningjava;

public class array {
    public static void main(String[] args) {
        int marks[];
        marks = new int[6];

        String[] friends = new String[5];
        friends[0] = "Ali";
        friends[1] = "Ahmed";
        friends[2] = "Usman";
        friends[3] = "Omar";
        friends[4] = "Yasser";
        

        marks[0] = 100;
        marks[1] = 90;
        marks[2] = 80;
        marks[3] = 70;
        marks[4] = 60;
        marks[5] = 50;

        int length;
        Scanner input = new Scanner(System.in);

        System.out.println("How many friends name that you are gonna enter?");
        length = input.nextInt();

        String[] names = new String[length];

        for (int counter = 0; counter < names.length; counter++) {
            System.out.println("Enter your friend name: "+ counter);
            names[counter] = input.next();
        }

        System.out.println("The names of your friends are:");
        for (int counter = 0; counter < names.length; counter++) {
            System.out.println(names[counter]);
        }
    }
}