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
            charge = 2 * 20 + (parkingHours - 2) * 10;
    }

    public void displayParkingDetails() {
        System.out.println("\nVehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + charge);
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
            charge = 2 * 50 + (parkingHours - 2) * 30;
    }

    public void displayParkingDetails() {
        System.out.println("\nVehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + charge);
    }
}

public class Parking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle number: ");
        String number = sc.nextLine();

        System.out.print("Enter vehicle type (2 for Two Wheeler, 4 for Four Wheeler): ");
        int type = sc.nextInt();

        System.out.print("Enter parking hours: ");
        int hours = sc.nextInt();

        VehicleParking vehicle;

        if (type == 2)
            vehicle = new TwoWheeler(number, hours);
        else if (type == 4)
            vehicle = new FourWheeler(number, hours);
        else {
            System.out.println("Invalid vehicle type!");
            sc.close();
            return;
        }

        ParkingCharge pc = (ParkingCharge) vehicle;

        pc.calculateCharge();
        pc.displayParkingDetails();

        sc.close();
         }
}