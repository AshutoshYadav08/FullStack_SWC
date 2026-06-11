class MyThread extends Thread {


    public  static synchronized  int count = 0;

    private String name;

    MyThread(String name) {
        this.name = name;
    }

    public void run() {
        for(int i = 1; i <= 50000; i++) {
            // System.out.println(name + " : " + i);
                // count = count +1;
                count++;
            // try {
            //     Thread.sleep(500);
            // } catch (InterruptedException e) {
            //     e.printStackTrace();
            // }
        }
    }
}

public class Main {
    public static void main(String[] args) {

        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");

        t1.start();
        t2.start();
        // try {
            // t2.join();
        // } catch (InterruptedException e) {
        //     e.printStackTrace();
        // }

        System.out.println("Main thread continues...");
        System.out.println(MyThread.count);
        for(int i = 0;i<1000000000;i++);
        System.out.println(MyThread.count);
    }
}