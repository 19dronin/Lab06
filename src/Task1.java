import java.util.Scanner;
public class Task1
{
    public static void main(String[] args)
    {
        //CtoFConverter
        Scanner input = new Scanner(System.in);
        double fahrenheit;
        boolean valid = false;
        double theCelius;
        while(!valid)
        {
            System.out.print("Please enter a temperature in fahrenheit: ");
            if(input.hasNextDouble())
            {
                fahrenheit = input.nextDouble();
                valid = true;
                theCelius = (fahrenheit - 32) * 5/9;
                System.out.println("The temperature in Celsius is: " + theCelius);
            }
            else
            {
                System.out.println("Invalid input. Please enter a valid number. ");
                input.next();

            }
        }

    }
}
