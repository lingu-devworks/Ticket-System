import java.io.FileOutputStream;
import java.io.IOException;


public class BinaryWrite {
    public static void main(String[] args) {
        try{
            FileOutputStream fos = new FileOutputStream("binary.dat");

            String data = "name:Kumar\n" + "Age:21\n" + "Father's Name:Ravisankar\n" + "Mother's Name:Ramalakshmi\n" + "Course Name:B.E.CSE\n" + "Language Known: Tamil,English,Kannada\n";
            byte[] bytes = data.getBytes();
            fos.write(bytes);
            fos.close();
            System.out.println("Binary File Writen Successfully"); 
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
