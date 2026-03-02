//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class BirthMonth {
    public static void main(String[] args) {
        // PSEUDO-CODE:
        // 1) Prompt for month 1-12
        // 2) If hasNextInt() read month; clear buffer
        // 3) If 1 <= month <= 12 print echo; else print error with the value
        // 4) If invalid (non-integer), read as String and print friendly error

        Scanner in = new Scanner(System.in);

        int month = 0;
        String trash = "";

        System.out.print("Enter your birth month (1-12): ");

        if (in.hasNextInt()) {
            month = in.nextInt();
            in.nextLine(); // clear buffer

            if (month >= 1 && month <= 12) {
                System.out.println("Your birth month is: " + month);
            } else {
                System.out.println("You entered an incorrect month value: " + month);
            }
        } else {
            trash = in.nextLine();
            System.out.println("\nYou said your month was: " + trash);
            System.out.println("Run the program again and enter an integer between 1 and 12.");
        }
    }
}