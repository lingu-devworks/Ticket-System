import java.io.*;

class Coach implements Serializable{
    String name = "Sachin";
}

public class SerializationExample {
   public static void main(String[] args) {
try {
    Coach c1 = new Coach();
    FileOutputStream f1 = new FileOutputStream("Coach.txt");
    ObjectOutputStream o1 = new ObjectOutputStream(f1);
    o1.writeObject(c1);
    o1.close();
    f1.close();
    System.out.println("Serialized Successfully");

} catch (Exception e) {
    // TODO: handle exception
    System.out.println(e);
}
   
    
   } 
}
