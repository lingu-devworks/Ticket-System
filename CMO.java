class Student{
    String name;
    int age;
    String course;


void mark(){
    System.out.println(name+"is Studying"+course);
}

void show(){
    System.out.println("----- Show Students Details -----");
    System.out.println("NAME :" +name);
    System.out.println("AGE :" +age);
    System.out.println("COURSE :" +course);
    System.out.println("-----  -----");

}
}

public class CMO{
    public static void main(String[]args){
        Student s1=new Student();
        s1.name="Lingu";
        s1.age=22;
        s1.course="Java Fullstack";


        Student s2=new Student();
        s2.name="Kumar";
        s2.age=22;
        s2.course="Python Fullstack";

        s1.show();
        s2.show();
        s1.mark();
        s2.mark();
    }
}