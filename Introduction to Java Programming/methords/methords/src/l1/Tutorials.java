package methords.methords.src.l1;
public class Tutorials {
    public static void main(String[] args) {
        System.out.println(Student.nostudents);
        Student anil = new Student();
        Student shreesh = new Student();

        anil.name = "Anil";
        anil.age = 24;

        shreesh.name = "Shreesh";
        shreesh.age = 25;

        anil.introduce();
        shreesh.introduce();

        Student.howmanystudents();
    }
}
