import java.util.Scanner;

public class mark{
   public static void main(String[]args){
    Scanner scan=new Scanner(System.in);
    System.out.println("Enter the value");
    int num=scan.nextInt();
    
    if(num>80 && num<=100){
        System.out.println("Grade A");
        }
        else if(num>60 && num<=80){
            System.out.println("Grade B");
        }
        else if(num>40 && num<=60){
            System.out.println("Grade c");
        }
        else{
            System.out.println("Fail");
        }
   }
}



