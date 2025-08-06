package VehicleParrkingSimulation;

public class Parking {
    public static void main(String[] args) {
        Car c1 = new Car();
        Car c2 = new Car();
        Car c3 = new Car();
        Car c4 = new Car();

        Bike b1 = new Bike();
        Bike b2 = new Bike();
        Bike b3 = new Bike();

        Truck t1 = new Truck();
        Truck t2 = new Truck();
        Truck t3 = new Truck();

        Vehicle[] vehicle = { c1, c2, c3, c4, b1, b2, b3, t1, t2, t3 };

        int totalRevenue = c1.parkingCharge() + t1.parkingCharge() + b1.parkingCharge();

        System.out.println("Total parking capacity: " + vehicle.length);
        System.out.println("Total Revenue earned: " + totalRevenue);

    }

}
