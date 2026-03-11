import java.util.Scanner;
import vehicle.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ParkingLot parkingLot = new ParkingLot(10);

        while (true) {

            System.out.println("\n===== Parking Lot System =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Show Available Slots");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Enter Vehicle Number:");
                    String number = sc.next();

                    System.out.println("Vehicle Type (1-Car 2-Bike 3-Truck):");
                    int type = sc.nextInt();

                    Vehicle vehicle;

                    if (type == 1)
                        vehicle = new Car(number);
                    else if (type == 2)
                        vehicle = new Bike(number);
                    else
                        vehicle = new Truck(number);

                    Ticket ticket = parkingLot.parkVehicle(vehicle);

                    if (ticket != null)
                        System.out.println("Ticket Generated: " + ticket.getTicketId());

                    break;

                case 2:

                    System.out.println("Enter Ticket ID:");
                    int ticketId = sc.nextInt();

                    parkingLot.removeVehicle(ticketId);

                    break;

                case 3:

                    parkingLot.showAvailableSlots();

                    break;

                case 4:

                    System.exit(0);
            }
        }
    }
}