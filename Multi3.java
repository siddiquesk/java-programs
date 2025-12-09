class SharedResource {
    // synchronized method
    public synchronized void printProcess(String name) {
        for(int i=0; i<=10; i++) {
            System.out.println(name + " " + i);
            try {
                Thread.sleep(100);  // slow down for clarity
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Process1 implements Runnable {
    SharedResource sr;
    Process1(SharedResource sr) { this.sr = sr; }
    public void run() {
        sr.printProcess("Process1");
    }
}

class Process2 implements Runnable {
    SharedResource sr;
    Process2(SharedResource sr) { this.sr = sr; }
    public void run() {
        sr.printProcess("Process2");
    }
}

class Process3 extends Thread {
    SharedResource sr;
    Process3(SharedResource sr) { this.sr = sr; }
    public void run() {
        sr.printProcess("Process3");
    }
}

public class Multi3 {
    public static void main(String args[]) {
        SharedResource sr = new SharedResource();

        Thread t1 = new Thread(new Process1(sr));
        Thread t2 = new Thread(new Process2(sr));
        Process3 p3 = new Process3(sr);

        t1.start();
        t2.start();
        p3.start();
    }
}
