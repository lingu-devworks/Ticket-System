
class NumberThread extends Thread{
    public void run(){
        for(int q = 1; q<=7; q++){
            System.out.println("Numbers: " + q);
        }
    }
}
class AlphabetThread extends Thread{
    public void run(){
        for(char x = 'A'; x<='G'; x++){
            System.out.println("Letters: " + x);
        }
    }
}
public class MultiThreadExample {
    public static void main(String[] args) {
        NumberThread t1 = new NumberThread();
        AlphabetThread t2 = new AlphabetThread();
         t1.start();
         t2.start();
    }
}
