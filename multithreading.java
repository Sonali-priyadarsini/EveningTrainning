class Multi extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread 1 is running " + i);
        }
    }
}

class MultiThreading extends Thread {
    public void run() {
        for (int j = 0; j < 5; j++) {
            System.out.println("Thread 2 is running " + j);
        }
    }
}

public class multithreading {
    public static void main(String[] args) {
        Multi t1 = new Multi();
        MultiThreading t2 = new MultiThreading();

        t1.start();
        t2.start();
    }
}