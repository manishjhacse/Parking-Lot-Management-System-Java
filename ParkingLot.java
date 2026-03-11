import java.util.*;
import vehicle.Vehicle;

public class ParkingLot {

    private List<ParkingSlot> slots;
    private Map<Integer, Ticket> activeTickets;
    private int ticketCounter;

    public ParkingLot(int capacity) {

        slots = new ArrayList<>();
        activeTickets = new HashMap<>();
        ticketCounter = 1;

        for (int i = 1; i <= capacity; i++) {
            slots.add(new ParkingSlot(i));
        }
    }

    public Ticket parkVehicle(Vehicle vehicle) {

        for (ParkingSlot slot : slots) {

            if (slot.isAvailable()) {

                slot.parkVehicle(vehicle);

                Ticket ticket = new Ticket(ticketCounter++, vehicle, slot.getSlotNumber());

                activeTickets.put(ticket.getTicketId(), ticket);

                return ticket;
            }
        }

        System.out.println("Parking Lot Full");
        return null;
    }

    public void removeVehicle(int ticketId) {

        Ticket ticket = activeTickets.get(ticketId);

        if (ticket == null) {
            System.out.println("Invalid Ticket ID");
            return;
        }

        int slotNumber = ticket.getSlotNumber();

        ParkingSlot slot = slots.get(slotNumber - 1);

        slot.removeVehicle();

        activeTickets.remove(ticketId);

        System.out.println("Vehicle Removed from Slot " + slotNumber);
    }

    public void showAvailableSlots() {

        System.out.println("Available Slots:");

        for (ParkingSlot slot : slots) {

            if (slot.isAvailable()) {
                System.out.println("Slot " + slot.getSlotNumber());
            }
        }
    }
}