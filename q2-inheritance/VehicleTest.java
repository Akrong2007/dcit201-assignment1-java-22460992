// Name: Ebenezer Akrong | Student ID: 22460992 | Question 2
import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GR-2345-24", 14, 3.00, "Legon - Madina"),
            new Taxi("GR-3456-24", 10.00, true),
            new IntercityBus("GR-4567-24", 50, 25.00, "ABC Transport"),
            new VipBus("GR-5678-24", 30, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf(Locale.US, "%s | 20 km fare: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
