//class definition
//subclass
public class ImportedCar extends Car
{
    public ImportedCar(String id, String b, String m, String c, double p)
    {
        super(id,b,m,c,p);
    }
    public double calcFinalPrice()
    {
        return getBasePrice() + (getBasePrice() * 0.10);
    }
}