//Oleksandra Chebotar
// C00325201
//26.11.2026
//Lab 9
public class ImportDutyDriver
{
    public static void main(String[] args)
    {
        RoadVehicle[] vehicles = {
            new Car("Toyota", "Corolla", 25000.00),
            new HGV("Volvo", "FH", 90000.00)
        };

        for (RoadVehicle vehicle : vehicles)
        {
            System.out.printf("%s%nImport duty: $%.2f%n%n",
                    vehicle, vehicle.calculateDuty());
        }
    }
}
