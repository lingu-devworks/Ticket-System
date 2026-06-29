import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TextFileRead {
    public static void main(String[] args) {
        try {
            File file = new File("textfile.txt");
            Scanner scan = new Scanner(file);

            while (scan.hasNextLine()) {
                System.out.println(scan.nextLine());
            }
            scan.close();
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
}
