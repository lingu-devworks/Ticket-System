
class MyThread extends Thread{
    public void run(){
        for(int z = 1; z <=5; z++){
            System.out.println("Thread is Running: " +z );
        }
    }
}

public class ThreadExample {
  public static void main(String[] args) {
    MyThread m1 = new MyThread();
    m1.start();
  }  
}
