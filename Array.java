import java.util.Scanner;
public class Array{
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);
        int arr[]=new int[3];
        System.out.println("enter 3 Number");

        for(int i=0; i<3; i++){
            arr[i]=scan.nextInt();
        }
        System.out.println("You Enter");
        for(int i=0; i<3; i++){
            System.out.println(arr[i]);
        }
    }
}