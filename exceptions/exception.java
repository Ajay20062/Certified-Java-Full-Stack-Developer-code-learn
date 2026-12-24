
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class exception {
    
    private static String s;

    public static void main(String[] args) throws FileNotFoundException{
        File file = new File("C://Data.txt");
        FileReader fr = new FileReader(file);
    }
}
/**
 * error is defined as problem caused due to wrong logic or syntak due to which we cannot execute the projram unless it is resolved.
 */