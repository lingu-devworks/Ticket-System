import java.io.File;

public class DeleteFile {
   public static void main(String[]args){
    File file = new File("Sample.txt");
    if (file.delete()) {
        System.out.println("Deleted: " + file.getName());
    } else {
        System.out.println("Failed to Delete");
    }
   }  
}
