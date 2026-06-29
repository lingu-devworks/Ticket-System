import java.io.File;
import java.io.IOException;

public class CreateFileexample {
    public static void main(String[] args) {
        try {
            File file = new File("Sample.txt");
            if(file.createNewFile()){
                System.out.println("File Created :" + file.getName());
            }else{
                System.out.println("File is Already Exists");
            }
        } catch (IOException e) {
            System.out.println("Error Occured.");
            e.printStackTrace();
        }
    }
}
