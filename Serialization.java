import java.io.*;

class Student implements Serializable{
    int id;
    String name;

    Student(int id, String name){
        this.id = id;
        this.name = name;
    }
    void Display(){
        System.out.println("student Id: " +id);
        System.out.println("Student Name: " +name);
    }
}

public class Serialization {
    public static void main(String[] args) {
        try {
            Student s1 = new Student(33, "Kumar");
            FileOutputStream fos = new FileOutputStream("Student.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(s1);
            System.out.println("Object Serialized Successfully");
            oos.close();
            fos.close();
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }
        //Deserialization
        try{
            FileInputStream fis = new FileInputStream("Student.txt");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Student s2 = (Student)ois.readObject();
            System.out.println("\n Object Deserialized Successfully");
            s2.Display();
            ois.close();
            fis.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
