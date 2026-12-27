/**
 * Name: Phoebe Asase
 * Student ID: 22451642
 */
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
            new Taxi("GW-4321-24", 5.0, true),
            new IntercityBus("GT-7788-24", 45, 15.0, "STC"),
            new VipBus("GE-9900-24", 40, 20.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(20));
        }
    }
}