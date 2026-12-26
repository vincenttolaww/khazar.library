import java.util.ArrayList;

public class Task2 {
    public static void main(String[] args) {
        String[] data = {"12", "7", "abc", "20", "3.5", "9"};
        ArrayList<Integer> numbers = new ArrayList<>();
        int sum = 0;
        for (String item : data) {
            try {
                int value = Integer.parseInt(item);
                numbers.add(value); sum += value;
            } catch (NumberFormatException e) { System.out.println("Skipped: " + item); }
        }
        double average = numbers.isEmpty() ? 0 : (double) sum / numbers.size();
        System.out.println("List: " + numbers); System.out.println("Sum: " + sum); System.out.println("Average: " + average);
    }
}
