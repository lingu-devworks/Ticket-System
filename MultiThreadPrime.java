


class MyThread extends Thread{
    public void run(){
        int n = 17;
        int count = 0;
        for(int z = 1; z<=n; z++){
            if( n % z == 0){
                count++;
            }
        }
        if(count == 2){
            System.out.println("is PrimeNumber");
        }else{
            System.out.println("is not PrimeNumber");
        }
    }
}
public class MultiThreadPrime {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}
