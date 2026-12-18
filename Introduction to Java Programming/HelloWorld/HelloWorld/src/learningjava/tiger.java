package learningjava;

public class tiger {
    public static void main(String[] args) {
        /*
         * int[] marks1 = {44, 55, 88, 99, 66, 44};
         * 
         * int totalmarks = 0;
         * 
         * for (int counter = 0; counter < marks1.length; counter++) {
         * totalmarks += marks1[counter];
         * }
         * System.out.println("Total marks: " + totalmarks);
         * 
         * int[][] studentsmarks = new int[3][3];
         * studentsmarks[0][0] = 22;
         * studentsmarks[2][1] = 96;
         * 
         * System.out.println(studentsmarks[0][0]);
         * System.out.println(studentsmarks[2][1]);
         * System.err.println(studentsmarks[1][2]);
         */

        // 3D array
        int[][][] studentsmarks3D = new int[3][2][2];

        // Student 1
        studentsmarks3D[0][0][0] = 55;
        studentsmarks3D[0][0][1] = 65;
        studentsmarks3D[0][1][0] = 53;
        studentsmarks3D[0][1][1] = 63;
        // Student 2
        studentsmarks3D[1][0][0] = 70;
        studentsmarks3D[1][0][1] = 72;
        studentsmarks3D[1][1][0] = 68;
        studentsmarks3D[1][1][1] = 75;
        // Student 3
        studentsmarks3D[2][0][0] = 80;
        studentsmarks3D[2][0][1] = 85;
        studentsmarks3D[2][1][0] = 78;
        studentsmarks3D[2][1][1] = 82;

        for (int sno = 0; sno < studentsmarks3D.length; sno++) {
            System.out.println("Student number: " + (sno + 1));
            for (int exam = 0; exam < studentsmarks3D[sno].length; exam++) {
                System.out.println("Exam: " + (exam + 1));
                System.out.println("Marks are:");
                for (int marks = 0; marks < studentsmarks3D[sno][exam].length; marks++) {
                    System.out.print(studentsmarks3D[sno][exam][marks] + "\t");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
