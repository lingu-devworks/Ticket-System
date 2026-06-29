import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Byte1 {
    public static void main(String[] args) {
        try {
            FileOutputStream Data = new FileOutputStream("test.txt");
            Data.write('A');
            Data.close();

            FileInputStream fis = new FileInputStream("test.txt");
            int data = fis.read();
            System.out.println((char)data);

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }
    }
}
