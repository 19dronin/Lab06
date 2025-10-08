import java.util.Scanner;
public class Task3
{
    public static void main(String[] args)
    {
        double theLength;
        double theWidth;
        boolean valid = true;
        String trash = "";

        do
        {
            Scanner input = new Scanner(System.in);
            System.out.print("Please enter the length of the rectangle ");
            theLength = input.nextDouble();
            System.out.print("Please enter the width of the rectangle ");
            theWidth = input.nextDouble();

            if (theLength <= 0 || theWidth <= 0)
            {
                System.out.println("Invalid input. Length and width must be positive numbers. Please try again.");
            }
            else
            {
                valid = true;
            }
        }


        while(!valid);
        {
            double theArea = theLength * theWidth;
            double thePerimeter = 2 * (theLength + theWidth);
            System.out.println("The area of the rectangle is: " + theArea);
            System.out.println("The perimeter of the rectangle is: " + thePerimeter);
            valid = true;
        }

    }

}
