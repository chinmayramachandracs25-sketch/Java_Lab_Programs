class BusReservation {
    int availableSeats = 1;

    
    void bookSeat(String name) {
        if (availableSeats > 0) {
            System.out.println(name + " is booking the seat");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(name + " booked successfully");
        } else {
            System.out.println(name + ": Seat not available");
        }
    }

    
    synchronized void safeBookSeat(String name) {
        if (availableSeats > 0) {
            System.out.println(name + " is booking the seat");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(name + " booked successfully");
        } else {
            System.out.println(name + ": Seat not available");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    String name;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        this.bus = bus;
        this.name = name;
        this.sync = sync;
    }

    public void run() {
        if (sync)
            bus.safeBookSeat(name);
        else
            bus.bookSeat(name);
    }
}

public class Main {
    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("Name: Chinmay Ramachandra Hegde");
        System.out.println("USN: 1BM25CS102");

        
        System.out.println("\nWithout Synchronization:");

        BusReservation b1 = new BusReservation();

        Customer c1 = new Customer(b1, "Customer 1", false);
        Customer c2 = new Customer(b1, "Customer 2", false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        System.out.println("Remaining seats: " + b1.availableSeats);

        
        System.out.println("\nWith Synchronization:");

        BusReservation b2 = new BusReservation();

        Customer c3 = new Customer(b2, "Customer 1", true);
        Customer c4 = new Customer(b2, "Customer 2", true);

        c3.start();
        c4.start();

        c3.join();
        c4.join();

        System.out.println("Remaining seats: " + b2.availableSeats);
    }
}