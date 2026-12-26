import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Leyla"); students.add("Anar"); students.add("Rashad"); students.add("Nigar"); students.add("Elchin");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter index: ");
        try {
            int index = scanner.nextInt();
            System.out.println("Result: " + students.get(index));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("No such index. Enter a number between 0 and 4.");
        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}
