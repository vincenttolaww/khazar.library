import java.util.ArrayList;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Password: ");
        String p = sc.nextLine();
        boolean len = p.length() >= 8, upper = false, lower = false, digit = false, symbol = false;
        for (int i = 0; i < p.length(); i++) {
            char ch = p.charAt(i);
            if (Character.isUpperCase(ch)) upper = true;
            if (Character.isLowerCase(ch)) lower = true;
            if (Character.isDigit(ch)) digit = true;
            if (!Character.isLetterOrDigit(ch)) symbol = true;
        }
        int score = 0;
        ArrayList<String> missing = new ArrayList<>();
        if (len) score++; else missing.add("at least 8 characters");
        if (upper) score++; else missing.add("uppercase letter");
        if (lower) score++; else missing.add("lowercase letter");
        if (digit) score++; else missing.add("digit");
        if (symbol) score++; else missing.add("symbol");
        String level = score <= 2 ? "Weak" : score <= 4 ? "Medium" : "Strong";
        System.out.println("Score: " + score + "/5 -> " + level);
        if (!missing.isEmpty()) System.out.println("Missing: " + String.join(", ", missing));
    }
}
