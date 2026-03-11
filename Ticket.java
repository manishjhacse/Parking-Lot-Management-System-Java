import vehicle.Vehicle;
import java.time.LocalDateTime;

public class Ticket {

    private int ticketId;
    private Vehicle vehicle;
    private int slotNumber;
    private LocalDateTime entryTime;

    public Ticket(int ticketId, Vehicle vehicle, int slotNumber) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.slotNumber = slotNumber;
        this.entryTime = LocalDateTime.now();
    }

    public int getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
}