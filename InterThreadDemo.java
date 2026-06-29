class NotificationMessage() {
    synchronized void printMessage() {
        System.out.println("Waiting for Notification...");

        try {
            wait();
        } catch (InterruptedException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        System.out.println("Notification Received...");
    }
    synchronized void sendNotification() {
        System.out.println("Sending Notification...");

        notify();
    }
}

public class InterThreadDemo {
    public static void main(String[] args) {
        NotificationMessage msg = new NotificationMessage();
        Thread t1 = new Thread(()-> {
            msg.printMessage();
        });
        Thread t2 = new Thread(()-> {
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                // TODO: handle exception
               
            }
         msg.sendNotification();   
        });
        t1.start();
        t2.start();
    }
}
