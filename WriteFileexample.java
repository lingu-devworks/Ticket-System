import java.io.FileWriter;
import java.io.IOException;

public class WriteFileexample {
  public static void main(String[] args) {
    try {
        FileWriter Writer = new FileWriter("Sample.txt");
        Writer.write("Hello Kumar ! \nWelcome to Java File Handling");
        Writer.close();
        System.out.println("Successfully Writen to the File");
    } catch (IOException e) {
        // TODO: handle exception
          e.printStackTrace(); 
    }
  }  
}
