import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Text: ");
        String text = sc.nextLine();
        if (text.trim().isEmpty()) { System.out.println("Text is empty."); return; }
        String[] words = text.trim().split("\\s+");
        int vowels = 0, consonants = 0, digits = 0, spaces = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));
            if (Character.isLetter(ch)) { if ("aeiou".indexOf(ch) >= 0) vowels++; else consonants++; }
            else if (Character.isDigit(ch)) digits++;
            else if (ch == ' ') spaces++;
        }
        String longest = words[0];
        for (int i = 1; i < words.length; i++) if (words[i].length() > longest.length()) longest = words[i];
        System.out.println("Words: " + words.length); System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants); System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces); System.out.println("Longest word: " + longest);
    }
}
