class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 1: " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
    }
}

public class Multi1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();  // run method ko call karta hai internally
    }
}
