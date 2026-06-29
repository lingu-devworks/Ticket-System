import java.io.FileWriter;

public class AppendFile {
    public static void main(String[]args) throws Exception{
        FileWriter writer = new FileWriter("Sample.txt",true);
        writer.write("\nThis line is Appended");
        writer.close();
        System.out.println("Appended Successfully");
    }
}
