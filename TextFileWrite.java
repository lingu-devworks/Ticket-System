import java.io.FileWriter;
import java.io.IOException;

public class TextFileWrite {
    public static void main(String[]args){
        try {
            FileWriter writer = new FileWriter("textfile.txt");
            writer.write("Hello Kumar\n");
            writer.write("Welcome to java handling");
            writer.close();
        } catch (IOException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
}
