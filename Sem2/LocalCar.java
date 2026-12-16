//class definition
//subclass
public class LocalCar extends Car
{
    public LocalCar (String id, String b, String m, String c, double p)
    {
        super(id,b,m,c,p);
    }
    public double calcFinalPrice()
    {
        return getBasePrice() + (getBasePrice() * 0.05);
    }
}