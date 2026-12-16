//class definition
public abstract class Car
{
    private String id;
    private String brand;
    private String model;
    private String color;
    private double basePrice;
    private boolean isSold;
    
    public Car (String id, String brand, String model, String color, double basePrice)//constructor
    {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.basePrice = basePrice;
    }
    public String getId ()
    {
        return id;
    }
    public String getBrand ()
    {
        return brand;
    }
    public String getModel ()
    {
        return model;
    }
    public String getColor ()
    {
        return color;
    }
    public double getBasePrice ()
    {
        return basePrice;
    }
    public boolean getIsSold ()
    {
        return isSold;
    }
    public void updateCarPrice (double basePrice)
    {
        this.basePrice = basePrice;
    }
    public void setId (String id)
    {
        this.id = id;
    }
    public void setBrand (String brand)
    {
        this.brand = brand;
    }
    public void setColor (String color)
    {
        this.color = color;
    }
    public void markAsSold (boolean isSold)
    {
        this.isSold = isSold;
    } 
    public void setDetails (String id, String b, String m, String c, double bP)
    {
        this.id = id;
        brand = b;
        model = m;
        color = c;
        basePrice = bP;
    }
    public abstract double calcFinalPrice ();
    public String toString ()
    {
        return "Car Details : " + "\nCar id : " + id + "\nCar Brand : " + brand + "\nCar Model : " + model + "\nCar Color : " + color + "\nCar basePrice : " + basePrice + "\n Sold? : " + isSold + "\nTotal Price After Tax" + calcFinalPrice();
    }
}