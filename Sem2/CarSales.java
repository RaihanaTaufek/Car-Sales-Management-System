//class definition
import java.util.*;
public class CarSales//change class system
{
    private Car[] carInventory;//composite object
    private int count;
    private int maxCapacity;
    
    public CarSales (int c)//constructor
    {
        carInventory = new Car[c];//array
        count = 0;
    }
    public void addNewCar (Car c)
    {
        if (count >= carInventory.length)
        {
            System.out.println("Inventory is Full. Cannot Add More.");
        }
        else
        {
            carInventory[count] = c;
            count++;
        }
    }
    public void removeCar(String id)
    {
        int foundIndex = -1;
        
        for (int n = 0; n < count; n++)
        {
            if (carInventory[n].getId().equalsIgnoreCase(id))
            {
                foundIndex = n;
                break;
            }
        }
        
        if (foundIndex != -1)
        {
            for (int f = foundIndex; f < count - 1; f++)
            {
                carInventory[f] = carInventory[f+1];
            }
            carInventory[count - 1] = null;
            count--;
            System.out.println("Car " + id + " removed successfully");
        }
        else
        {
            System.out.println("Car not found.");
        }
    }
    //display all cars
    public void displayAllCars()
    {
        System.out.println("Car List : ");
        for (int i = 0; i < count; i++)
        {
            Car c = carInventory[i];
            
            // POLYMORPHISM: Java decides which calculation to use here
            double finalPrice = c.calcFinalPrice(); 
            
            System.out.println("Car " + (i+1) + " [" + c.getId() + "]");
            System.out.println("  Brand : " + c.getBrand() + " " + c.getModel());
            
            // Helpful label to show type
            if (c instanceof ImportedCar) System.out.println("  Type  : IMPORTED (10% Tax applied)");
            else System.out.println("  Type  : LOCAL (3% Tax applied)");
            
            System.out.println("  Base  : RM " + c.getBasePrice());
            System.out.println("  Final : RM " + finalPrice); 
            System.out.println("  Status: " + (c.getIsSold() ? "[SOLD]" : "Available"));
            System.out.println("------------------------");
        }
        System.out.println("Number of Cars : " + count);
    }
    // search cars by price that the user input
    public void searchByPriceRange(double p1, double p2)
    {
        double price1 = p1;
        double price2 = p2;
        double temp = 0.00;
        boolean found = false;
        
        //changing the price if price 1 is smaller than price 2
        if (price2 < price1)
        {
            temp = price1;
            price1 = price2;
            price2 = temp;
        }
        System.out.println("Car within RM " + price1 + " And " + price2);
        for (int y = 0; y < count; y++)
        {
            if (price1 <= carInventory[y].getBasePrice() && price2 >= carInventory[y].getBasePrice())
            {
                System.out.println(" -" + carInventory[y].getId() + " Brand : " + carInventory[y].getBrand() + " Color : " + carInventory[y].getColor());
                found = true;
            }
        }
        if (!found)
        {
            System.out.println("No car within RM" + price1 + " and RM " + price2 + "was found.");
        }
    }
    public void searchByBrand(String sb)
    {
        boolean found = false;
        System.out.println("--- Search Results for: " + sb + " ---");    
        for(int i = 0; i < count; i++) 
        {
            // contains() allows partial matches (e.g., "Hon" finds "Honda")
            if  (carInventory[i].getBrand().toUpperCase().contains(sb.toUpperCase())) {
                System.out.println(carInventory[i].getId() + " - " + carInventory[i].getBrand() + " " + carInventory[i].getModel());
                found = true;
            }
        }
        if (!found) System.out.println("No cars found.");
    }
    public void processSale (String id)
    {
        boolean found = false;
        Scanner input = new Scanner(System.in);
        
        for (int x = 0; x < count; x++)
        {
            if (carInventory[x].getId().equalsIgnoreCase(id))
            {
                if (carInventory[x].getIsSold()) {
                    System.out.println("Error: Car is already sold!");
                    return;
                }

                double finalPrice = carInventory[x].calcFinalPrice();
                double basePrice = carInventory[x].getBasePrice();
                double taxAmount = finalPrice - basePrice;

                // 2. Show the details so user knows what they are selling
                System.out.println("\n--- CONFIRM SALE DETAILS ---");
                System.out.println(" Car Model  : " + carInventory[x].getBrand() + " " + carInventory[x].getModel());
                System.out.println(" Base Price : RM " + basePrice);
                System.out.println(" Total Tax  : RM " + taxAmount);
                System.out.println(" Final Cost : RM " + finalPrice);
                System.out.println("----------------------------");
            
                // 3. ASK FOR CONFIRMATION
                System.out.print("Are you sure you want to sell this car? (Y/N): ");
                String confirm = input.nextLine();

            if (confirm.equalsIgnoreCase("Y")) 
            {
                // 4. EXECUTE SALE
                carInventory[x].markAsSold(true);
                
                System.out.println("===TRANSACTION SUCCESSFUL===");
                System.out.println(" Receipt generated for " + carInventory[x].getId());
                carInventory[x].markAsSold(true);
            } 
            else 
            {
                // 5. CANCEL SALE
                System.out.println("... Sale Cancelled.");
            }
                found = true;
                break;
            }
        }
        if (!found)
            {
                System.out.println("Id not found");
            }
    }
    //update cars details
    public void updateCarDetails (String id, String b, String m, String c, Double bP, int n)
    {   
        if (n <= count && n >= 0)
        {
            carInventory[n].setDetails(id, b , m, c, bP);
        }
        else
        {
            System.out.println("Index is Invalid.");
        }
    }
    public void checkInventory ()
    {
        if (count == carInventory.length)
        {
            System.out.println("Inventory is Full.");
        }
        else
        {
            System.out.println("Inventory still has space. Current : " + count + "/" + carInventory.length);
        }
    }
    public void upgradeInventory (int n)
    {
        Car[] newInventory = new Car [carInventory.length + n];
        
        for (int c = 0; c < count; c++)
        {
            newInventory[c] = carInventory[c];
        }
        
        carInventory = newInventory;
        System.out.println("Inventory Upgraded. New Capacity : " + carInventory.length);
    }
    public int getCount()
    {
        return count;
    }
    public Car getCar(int i)
    {
        if (i >= 0 && i < count)
        {
            return carInventory[i];
        }
        return null;
    }
}