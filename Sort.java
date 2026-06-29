import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    List<Integer> marks;
    
    Student(String name, List<Integer>marks){
        this.name = name;
        this.marks = marks;
    }
    
    double getAverage(){
        return marks.stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0.0);
    }
    
    String getGrade(){
        double avg = getAverage();
        
        if (avg >= 90) return "A";
        else if (avg >= 75) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F";
    }
}

public class Sort {
    public static void main(String[] args){
        List<Student> students = Arrays.asList(
            new Student("Gokul",
                Arrays.asList(85, 90, 88)),
            
        
            new Student("Arun",
                Arrays.asList(70, 65, 60)),
            
            
            new Student("Vijay",
                Arrays.asList(95, 92, 98))
            );
            
            students.stream()
                    .forEach(s -> {
                        System.out.println("name: " + s.name);
                        
                        System.out.println("Average: " + s.getAverage());
                        
                        System.out.println("Grade: " + s.getGrade());
                    });
       
    }
}