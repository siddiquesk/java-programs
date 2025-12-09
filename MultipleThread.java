class MyThread extends Thread {
    private String name;

    MyThread(String name) {
        this.name = name;
    }

    public void run() {
        for(int i = 1; i <= 5; i++) {
            System.out.println(name + " running: " + i);
            try {
                Thread.sleep(400);
            } catch(InterruptedException e) {}
        }
    }
}

public class MultipleThread {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Thread A");
        MyThread t2 = new MyThread("Thread B");
        t1.start();
        t2.start();
    }
}
