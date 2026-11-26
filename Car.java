//Oleksandra Chebotar
// C00325201
//26.11.2026
//Lab 9
public class Car extends RoadVehicle
{
    // Constructor for creating a car
    public Car(String make, String model, double importPrice)
    {
        // Pass the car details to the base RoadVehicle class
        super(make, model, importPrice);
    }

    @Override
    public double calculateDuty()
    {
        // A car has a 10 percent import duty
        return getImportPrice() * CARTAXRATE;
    }
}
