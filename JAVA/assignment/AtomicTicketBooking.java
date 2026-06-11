package assignment;

import java.util.concurrent.atomic.AtomicInteger;

class FlightBooking {
    // Lock-free variable representing the remaining flight seats
    private final AtomicInteger availableSeats;

    public FlightBooking(int initialSeats) {
        this.availableSeats = new AtomicInteger(initialSeats);
    }

    public boolean bookSeat(String userName) {
        int currentSeats;
        do {
            // Step 1: Read the current value
            currentSeats = availableSeats.get();
            
            // Step 2: Check if there are seats left
            if (currentSeats <= 0) {
                // System.out.println(userName + " failed to book. No seats available.");
                return false;
            }
            
            // Step 3: Compare-And-Swap (CAS)
            // It will only update to 'currentSeats - 1' if the value is STILL 'currentSeats'
            // If another thread modified it in the meantime, it returns false and the loop repeats
        } while (!availableSeats.compareAndSet(currentSeats, currentSeats - 1));

        System.out.println(">>> " + userName + " successfully booked seat #" + currentSeats + ". Seats left: " + (currentSeats - 1));
        return true;
    }
}

public class AtomicTicketBooking {
    public static void main(String[] args) {
        int totalSeats = 10;
        int totalUsers = 100;

        FlightBooking bookingSystem = new FlightBooking(totalSeats);
        Thread[] users = new Thread[totalUsers];

        System.out.println("Starting booking system with " + totalSeats + " seats and " + totalUsers + " users...");

        // Spawn 100 users attempting to book at roughly the same time
        for (int i = 0; i < totalUsers; i++) {
            final String userName = "User-" + (i + 1);
            users[i] = new Thread(() -> {
                bookingSystem.bookSeat(userName);
            });
            users[i].start();
        }

        // Wait for all user threads to complete
        for (int i = 0; i < totalUsers; i++) {
            try {
                users[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}