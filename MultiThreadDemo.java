class MyRunnable implements Runnable{
    @Override
    public void run(){
        for(int i=1; i<=3; i++){
            System.out.println("Thread Running Successfully");
            try {
                Thread.sleep(3000);
            } catch (Exception e) {
                // TODO: handle exception
                e.printStackTrace();
            }
        }
    }
}

public class MultiThreadDemo {
   public static void main(String[] args) {
    MyRunnable obj = new MyRunnable();
    Thread t1 = new Thread(obj);
    t1.start();
    for(int i=1; i<=2; i++){
        System.out.println("Main Thread Running Successfully");
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
   } 
}
