import java.util.Scanner;
public class Task2
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        double theGallons;
        double theEfficiency;
        double thePrice;
        boolean valid = false;

       do
       {
           System.out.println("Please enter the gallons of gas in the tank: ");
           theGallons = input.nextDouble();
           System.out.println("Please enter the fuel efficiency in miles per gallon: " );
           theEfficiency = input.nextDouble();
           System.out.println("Please enter the price of gas per gallon: ");
           thePrice = input.nextDouble();

       }
       while(!valid);
        {
            if(input.hasNextDouble())
            {
                double theRange = theGallons * theEfficiency;
                double theCost = theGallons * thePrice;
                System.out.println("The car can go " + theRange + " miles with the gas in the tank.");
                System.out.println("The cost to fill up the tank is: $" + theCost);
                valid = true;
            }
            else
            {
                System.out.println("Invalid input. Please enter a valid number. ");
                input.next();

            }
        }

    }
}
