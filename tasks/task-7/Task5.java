import java.util.HashMap;

public class Task5 {
    public static void main(String[] args) {
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("apple", 50); warehouse.put("pear", 0); warehouse.put("banana", 30);
        for (String product : warehouse.keySet()) {
            int quantity = warehouse.get(product);
            try { System.out.println(product + ": " + (100 / quantity)); }
            catch (ArithmeticException e) { System.out.println(product + ": quantity is zero, cannot calculate"); }
            finally { System.out.println(product + " checked"); }
        }
    }
}
