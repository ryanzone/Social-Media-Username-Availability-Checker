import java.util.*;

/**
 * ParkingLotSystem manages parking spots using open addressing
 * with linear probing.
 */
public class ParkingLotSystem {

    static class ParkingSpot {

        String licensePlate;
        long entryTime;
        boolean occupied;

        ParkingSpot() {
            occupied = false;
        }
    }

    private ParkingSpot[] table;
    private int capacity = 500;

    public ParkingLotSystem() {

        table = new ParkingSpot[capacity];

        for (int i = 0; i < capacity; i++)
            table[i] = new ParkingSpot();
    }

    private int hash(String plate) {
        return Math.abs(plate.hashCode()) % capacity;
    }

    /**
     * Park vehicle using linear probing.
     */
    public void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (table[index].occupied) {

            index = (index + 1) % capacity;
            probes++;
        }

        table[index].licensePlate = plate;
        table[index].entryTime = System.currentTimeMillis();
        table[index].occupied = true;

        System.out.println("Vehicle parked at spot " + index + " (" + probes + " probes)");
    }

    /**
     * Exit vehicle and compute fee.
     */
    public void exitVehicle(String plate) {

        int index = hash(plate);

        while (table[index].occupied) {

            if (table[index].licensePlate.equals(plate)) {

                long duration =
                        (System.currentTimeMillis() - table[index].entryTime) / 1000;

                double fee = duration * 0.01;

                table[index].occupied = false;

                System.out.println("Vehicle exited. Fee: $" + fee);
                return;
            }

            index = (index + 1) % capacity;
        }

        System.out.println("Vehicle not found");
    }

    public static void main(String[] args) {

        ParkingLotSystem lot = new ParkingLotSystem();

        lot.parkVehicle("ABC-1234");
        lot.parkVehicle("ABC-1235");
        lot.parkVehicle("XYZ-9999");

        lot.exitVehicle("ABC-1234");
    }
}