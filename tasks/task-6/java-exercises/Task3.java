import java.util.Random;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secret = new Random().nextInt(50) + 1, tries = 6, used = 0;
        boolean won = false;
        while (tries > 0 && !won) {
            System.out.print("Guess (1-50): ");
            int guess = sc.nextInt();
            if (guess < 1 || guess > 50) { System.out.println("Out of range, try again (no try used)."); continue; }
            tries--; used++;
            if (guess == secret) won = true;
            else if (guess < secret) System.out.println("Higher. " + tries + " tries left.");
            else System.out.println("Lower. " + tries + " tries left.");
        }
        if (won) System.out.println("You won in " + used + " tries!");
        else System.out.println("You lost. The number was " + secret);
    }
}
