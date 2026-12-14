import java.util.*;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

public class RailwayReservation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean[] seats = new boolean[11];

        seats[5] = true; 

        try {
            System.out.print("Enter seat number (1-10): ");                            // CHINMAY R HEGDE       USN:1BM25CS102                            
            int seat = sc.nextInt();

            if (seat < 1 || seat > 10) {
                throw new IllegalArgumentException("Invalid seat number!");
            }

            if (seats[seat]) {
                throw new SeatAlreadyBookedException(
                    "Seat already booked!"
                );
            }

            seats[seat] = true;
            System.out.println("Seat reserved successfully!");

        }
        catch (InputMismatchException e) {
            System.out.println("Incorrect input! Enter a number.");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Reservation process completed.");
            sc.close();
        }
    }
}
