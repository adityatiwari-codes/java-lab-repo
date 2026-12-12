interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20.0;
        }
        return (2 * 20.0) + ((parkingHours - 2) * 10.0);
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.printf("Total Charge   : Rs. %.2f%n", calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    public FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50.0;
        }
        return (2 * 50.0) + ((parkingHours - 2) * 30.0);
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.printf("Total Charge   : Rs. %.2f%n", calculateCharge());
    }
}

public class Q03b_ParkingChargeDemo {
    public static void main(String[] args) {
        // Runtime polymorphism using ParkingCharge reference
        ParkingCharge pc;

        pc = new TwoWheeler("KA-01-AB-1234", 5);
        System.out.println("--- Two Wheeler Parking ---");
        pc.displayParkingDetails();

        pc = new FourWheeler("KA-05-CD-5678", 4);
        System.out.println("\n--- Four Wheeler Parking ---");
        pc.displayParkingDetails();
    }
}
