//Oleksandra Chebotar
// C00325201
//26.11.2026
//Lab 9
public abstract class RoadVehicle implements ImportDuty
{
    private String make;
    private String model;
    private double importPrice;

    public RoadVehicle(String make, String model, double importPrice)
    {
        this.make = make;
        this.model = model;
        this.importPrice = importPrice;
    }

    public String getMake()
    {
        return make;
    }

    public String getModel()
    {
        return model;
    }

    public double getImportPrice()
    {
        return importPrice;
    }

    @Override
    public String toString()
    {
        return make + " " + model + " (import price: $"
                + String.format("%.2f", importPrice) + ")";
    }
}
