import java.util.Random;
import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Random generator = new Random();
        int val = generator.nextInt(10) + 1; // Random number between 1 and 10
        System.out.println(val);
        boolean correct = false;
        Scanner input = new Scanner(System.in);

        do {


            System.out.println("Please enter a number 1-10 ");
            int userVal = input.nextInt();
            if (userVal == val) {
                System.out.println("You guessed the correct number! " + val);
                correct = true;
            } else {
                System.out.println("Incorrect guess. Try again.");
                correct = false;
            }
        }
        while (!correct);
        {
        }
    }
}
