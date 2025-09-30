import java.util.Scanner;
import java.util.Random;

class InvalidRideTypeException extends Exception {
    public InvalidRideTypeException(String message) {
        super(message);
    }
}

abstract class Ride {
    private String driverName;
    private String vehicleNumber;
    private double distance;

    public Ride(String driverName, String vehicleNumber, double distance) {
        this.driverName = driverName;
        this.vehicleNumber = vehicleNumber;
        this.distance = distance;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public double getDistance() {
        return distance;
    }

    public abstract double calculateFare();
}

class BikeRide extends Ride {
    public BikeRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }

    public double calculateFare() {
        return getDistance() * 10;
    }
}

class CarRide extends Ride {
    public CarRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }

    public double calculateFare() {
        return getDistance() * 20;
    }
}

public class RideSharingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] bikeDrivers = {"Ravi", "Saurav", "Ankit", "Vikram"};
        String[] carDrivers = {"Amit", "Rahul", "Karan", "Siddharth"};

        String rideType = sc.nextLine().toLowerCase();
        double distance = sc.nextDouble();
        sc.nextLine();

        if (distance <= 0) {
            System.out.println("Distance must be greater than 0");
            return;
        }

        try {
            Ride ride;
            if (rideType.equals("bike")) {
                String driver = bikeDrivers[random.nextInt(bikeDrivers.length)];
                String vehicle = "BIKE" + (100 + random.nextInt(900));
                ride = new BikeRide(driver, vehicle, distance);
            } else if (rideType.equals("car")) {
                String driver = carDrivers[random.nextInt(carDrivers.length)];
                String vehicle = "CAR" + (100 + random.nextInt(900));
                ride = new CarRide(driver, vehicle, distance);
            } else {
                throw new InvalidRideTypeException("Invalid ride type");
            }

            System.out.println("Driver: " + ride.getDriverName());
            System.out.println("Vehicle No: " + ride.getVehicleNumber());
            System.out.println("Distance: " + ride.getDistance() + " km");
            System.out.println("Fare: ₹" + ride.calculateFare());

        } catch (InvalidRideTypeException e) {
            System.out.println(e.getMessage());
        }
    }
}
