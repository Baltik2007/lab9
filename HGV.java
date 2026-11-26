//Oleksandra Chebotar
// C00325201
//26.11.2026
//Lab 9
public class HGV extends RoadVehicle
{
    // Constructor for creating an HGV
    public HGV(String make, String model, double importPrice)
    {
        // Pass the vehicle details to the base RoadVehicle class
        super(make, model, importPrice);
    }

    // Calculate the import duty for this HGV
    @Override
    public double calculateDuty()
    {
        // An HGV has a 15 percent import duty
        return getImportPrice() * HGVTAXRATE;
    }
}
