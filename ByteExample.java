import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ByteExample {
  public static void main(String[]args){
    try {
         FileOutputStream fos = new FileOutputStream("test.txt");
    fos.write('A');
    fos.close();

    FileInputStream fis = new FileInputStream("test.txt");
    int data = fis.read();
    System.out.println((char)data);
    fis.close();

    } catch (Exception e) {
        // TODO: handle exception
        System.out.println(e);
        
    }
   
    
  }  
}
