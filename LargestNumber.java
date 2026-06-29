import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the value of num1");
        int num1 = scan.nextInt();
        System.out.println("Enter the value of num2");
        int num2 = scan.nextInt();


        if (num1 > num2){
            System.out.println("The number One is Largest");
        } else {
            System.out.println("The number Two is Largest ");
        }

        scan.close();
    }
}
