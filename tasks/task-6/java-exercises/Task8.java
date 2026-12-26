import java.util.Random;
import java.util.Scanner;

public class Task8 {
    static int judge(char player, char computer) {
        if (player == computer) return 0;
        if ((player == 'r' && computer == 's') || (player == 's' && computer == 'p') || (player == 'p' && computer == 'r')) return 1;
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); Random rnd = new Random(); char[] options = {'r', 'p', 's'}; int playerWins = 0, compWins = 0;
        while (playerWins < 3 && compWins < 3) {
            System.out.print("Your move (r/p/s): "); String in = sc.next().toLowerCase();
            if (in.length() != 1 || "rps".indexOf(in.charAt(0)) < 0) { System.out.println("Invalid input, try again."); continue; }
            char player = in.charAt(0), computer = options[rnd.nextInt(3)]; int result = judge(player, computer);
            System.out.print("Computer chose " + computer + ". ");
            if (result == 1) { playerWins++; System.out.print("You win the round."); } else if (result == -1) { compWins++; System.out.print("You lose the round."); } else System.out.print("Draw.");
            System.out.println(" Score " + playerWins + "-" + compWins);
        }
        System.out.println(playerWins == 3 ? "You win the match!" : "Computer wins the match!");
    }
}
