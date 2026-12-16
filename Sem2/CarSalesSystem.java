//class application
import java.util.StringTokenizer;
import java.io.*;
import java.util.Scanner;
public class CarSalesSystem
{
    public static void main  (String[] args)
    {
        Scanner scan = new Scanner(System.in);
        CarSales system = new CarSales(10);
        String inputFile = "input.txt";
        
        try {
            FileReader fr = new FileReader(inputFile);
            BufferedReader br = new BufferedReader(fr);
            
            String line = br.readLine();
            int i = 0;
            Car[] carArr = new Car[100];
            
                while (line != null)
                {
                    StringTokenizer st = new StringTokenizer(line, ";");
                        
                    String id = st.nextToken();
                    String brand = st.nextToken();
                    String model = st.nextToken();
                    String color = st.nextToken();
                    double price = Double.parseDouble(st.nextToken());
                    boolean isSold = Boolean.parseBoolean(st.nextToken());
                    
                    Car c = null;
                    if (id.startsWith("IMP")) {
                        c = new ImportedCar(id, brand, model, color, price);
                        c.markAsSold(isSold);
                    } else {
                        // Default all others to LocalCar
                        c = new LocalCar(id, brand, model, color, price);
                        c.markAsSold(isSold);
                    }
                    carArr[i] = c;
                    system.addNewCar(c);
                    i++;
                    line = br.readLine();
                }
                br.close();
                
                //print initial report
                System.out.println("Data Loaded Successfully");
            
        }
        catch (FileNotFoundException fnf)
        {
            System.out.println("File not Found.");
        }
        catch(EOFException eof)
        {
            System.out.println(eof.getMessage());
        }
        catch(IOException io)
        {
            System.out.println(io.getMessage());
        }
        
        //MAIN MENU
        int choice = 0;
        while (choice != 10)
        {
            System.out.println("\n   MAIN MENU");
            System.out.println("1. Cars Display");
            System.out.println("2. Add New Car");
            System.out.println("3. Remove Car");
            System.out.println("4. Search by Price Range");
            System.out.println("5. Search by Brand");
            System.out.println("6. Sell Car");
            System.out.println("7. Update Car Details");
            System.out.println("8. Check Inventory List");
            System.out.println("9. Expand Inventory List");
            System.out.println("10. Exit & Save");
            System.out.println("Enter Choice : ");
            
            choice = scan.nextInt(); 
            scan.nextLine();
            
            switch(choice)
            {
                //display
                case 1:
                    system.displayAllCars();
                    scan.nextLine();
                    break;
                //Add new Car
                case 2:
                    
                    String id = "";
                    while (true) {
                        System.out.print("Enter ID (Start with IMP or LOC): ");
                        id = scan.nextLine().toUpperCase();
                        if (id.startsWith("IMP") || id.startsWith("LOC")) break;
                        System.out.println("Invalid ID. Must start with IMP or LOC.");
                    }
                    System.out.print("Enter Brand: ");
                    String brand = scan.nextLine();
                    System.out.print("Enter Model: ");
                    String model = scan.nextLine();
                    System.out.print("Enter Color: ");
                    String color = scan.nextLine();
                    System.out.print("Enter Price: ");
                    double price = Double.parseDouble(scan.nextLine());
                    if (id.startsWith("IMP")) {
                        system.addNewCar(new ImportedCar(id, brand, model, color, price));
                        System.out.println("Imported Car Added!");
                    } else {
                        system.addNewCar(new LocalCar(id, brand, model, color, price));
                        System.out.println("Local Car Added!");
                    }
                    scan.nextLine();
                    break;
                //Remove Car
                case 3:
                    System.out.print("Enter ID to remove: ");
                    system.removeCar(scan.nextLine());
                    scan.nextLine();
                    break;
                //Search by price range between minimum and maximum
                case 4:
                    System.out.print("Min Price: ");
                    double min = Double.parseDouble(scan.nextLine());
                    System.out.print("Max Price: ");
                    double max = Double.parseDouble(scan.nextLine());
                    system.searchByPriceRange(min, max);
                    scan.nextLine();
                    break;
                //search by brand
                case 5:
                    System.out.println("Enter Brand (e.g. Honda): ");
                    String searchName = scan.nextLine();
                    system.searchByBrand(searchName);
                    scan.nextLine();
                    break;
                //Process Sale
                case 6:
                    System.out.print("Enter ID to sell: ");
                    String sellId = scan.nextLine();
                    
                    system.processSale(sellId);
                    scan.nextLine();
                    break;
                //Changing all of the single car details
                case 7:
                    System.out.print("Enter Index number of the car : ");
                    int index = Integer.parseInt(scan.nextLine());
                    
                    System.out.print("Enter ID: ");
                    String newId = scan.nextLine();
                    System.out.print("Enter Brand: ");
                    String newBrand = scan.nextLine();
                    System.out.print("Enter Model: ");
                    String newModel = scan.nextLine();
                    System.out.print("Enter Color: ");
                    String newColor = scan.nextLine();
                    System.out.print("Enter Price: ");
                    double newPrice = Double.parseDouble(scan.nextLine());
                    
                    system.updateCarDetails(newId, newBrand, newModel, newColor, newPrice, index);
                    System.out.print("Details updated!");
                    scan.nextLine();
                    break;
                //check array inventory or inventory list
                case 8:
                    system.checkInventory();
                    scan.nextLine();
                    break;
                //expand or add more inventory
                case 9:
                    System.out.print("How many extra slots do you want to add? : ");
                    int addIndex = Integer.parseInt(scan.nextLine());
                    system.upgradeInventory(addIndex);
                    scan.nextLine();
                    break;
                case 10:
                    //Exit & Save
                    try {
                        FileWriter fw = new FileWriter("input.txt"); 
                        BufferedWriter bw = new BufferedWriter(fw);
                        PrintWriter pw = new PrintWriter(bw);
                        
                        for (int k = 0; k < system.getCount(); k++)
                        {
                            Car c = system.getCar(k);
                            pw.println(c.getId() + ";" + c.getBrand() + ";" + c.getModel() + ";" + c.getColor() + ";" + c.getBasePrice() + ";" + c.getIsSold());
                        }
                        pw.close();
                        System.out.println("Report Saved to " + inputFile);
                        System.out.println("Exiting System. Goodbye!");
                    }  
                    
                    catch (IOException io) 
                    {
                        System.out.println("Error writing to file: " + io.getMessage());
                    }                    
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}