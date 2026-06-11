package assignment;

public class DeadlockRestaurant {
    public static void main(String[] args) {
        // The two shared resources
        final Object knife = new Object();
        final Object cuttingBoard = new Object();

        System.out.println("Starting the kitchen service...");

        Thread chef1 = new Thread(() -> {
            synchronized (knife) {
                System.out.println("Chef 1 grabbed the Knife.");
                
                // Sleep briefly to ensure Chef 2 has time to grab the Cutting Board
                try { Thread.sleep(50); } catch (InterruptedException e) {}
                
                System.out.println("Chef 1 is waiting for the Cutting Board...");
                synchronized (cuttingBoard) {
                    System.out.println("Chef 1 has both tools and is chopping vegetables!");
                }
            }
        }, "Chef-1");

        Thread chef2 = new Thread(() -> {
            // STUDENT CHALLENGE: Fix the deadlock!
            // Currently, Chef 2 grabs the Cutting Board first, then waits for the Knife.
            // To prevent the deadlock, change the acquisition order so both chefs 
            // grab the tools in the exact same order (e.g., Knife first, then Cutting Board).
            synchronized (cuttingBoard) {
                System.out.println("Chef 2 grabbed the Cutting Board.");
                
                try { Thread.sleep(50); } catch (InterruptedException e) {}
                
                System.out.println("Chef 2 is waiting for the Knife...");
                synchronized (knife) {
                    System.out.println("Chef 2 has both tools and is slicing meat!");
                }
            }
        }, "Chef-2");

        chef1.start();
        chef2.start();

        try {
            chef1.join();
            chef2.join();
        } catch (InterruptedException e) {
            System.out.println("Kitchen interrupted!");
        }
    }
}