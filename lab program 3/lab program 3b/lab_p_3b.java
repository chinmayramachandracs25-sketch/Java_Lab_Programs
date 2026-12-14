import java.util.Scanner;

interface ParkingCharge {
    void calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;
    double charge;

    VehicleParking(String number, String type, int hours) {
        vehicleNumber = number;
        vehicleType = type;
        parkingHours = hours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {

    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public void calculateCharge() {
        if (parkingHours <= 2)
            charge = parkingHours * 20;
        else
            charge = 40 + (parkingHours - 2) * 10;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs." + charge);
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {

    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public void calculateCharge() {
        if (parkingHours <= 2)
            charge = parkingHours * 50;
        else
            charge = 100 + (parkingHours - 2) * 30;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs." + charge);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Name: Chinmay Ramachandra Hegde");
        SSystem.out.println("USN: 1BM25CS102");
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Two Wheeler");
        System.out.println("2. Four Wheeler");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter vehicle number: ");
        String number = sc.next();

        System.out.print("Enter parking hours: ");
        int hours = sc.nextInt();

        ParkingCharge p;

        if (hours <= 0) {
            System.out.println("Invalid parking hours");
            return;
        }

        if (choice == 1)
            p = new TwoWheeler(number, hours);
        else if (choice == 2)
            p = new FourWheeler(number, hours);
        else {
            System.out.println("Invalid choice");
            return;
        }

        p.calculateCharge();
        p.displayParkingDetails();

        sc.close();
    }
}