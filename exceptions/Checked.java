import java.io.BufferedReader;
import java.io.FileReader;

public class Checked {
    public static void main(String[] args) {
        
        FileReader file = new FileReader("C:\\Users\\DELL\\OneDrive\\Documents\\GitHub\\Certified-Java-Full-Stack-Developer-code-learn\\exceptions\\ram.txt");
        BufferedReader Input = new BufferedReader(file);
        for(int c=0;c<3;c++){
            System.out.println(Input.readLine());
        }
        Input.close();
}
