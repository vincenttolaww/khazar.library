import java.util.ArrayList;
import java.util.HashMap;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) { super(message); }
}

public class Task6 {
    private static final HashMap<String, Double> accounts = new HashMap<>();
    private static final ArrayList<String> history = new ArrayList<>();

    public static void withdraw(String account, double amount) throws InsufficientBalanceException {
        if (!accounts.containsKey(account)) {
            history.add("[FAIL] " + account + " - " + amount);
            throw new IllegalArgumentException("Account " + account + " not found");
        }
        double balance = accounts.get(account);
        if (balance < amount) {
            history.add("[FAIL] " + account + " - " + amount);
            throw new InsufficientBalanceException("Insufficient balance in " + account);
        }
        accounts.put(account, balance - amount);
        history.add("[OK] " + account + " - " + amount);
        System.out.println("Withdrew " + amount + " from " + account + ". Remaining: " + accounts.get(account));
    }

    public static void main(String[] args) {
        accounts.put("AZ001", 200.0); accounts.put("AZ002", 100.0);
        try { withdraw("AZ001", 50.0); withdraw("AZ002", 500.0); }
        catch (Exception e) { System.out.println("ERROR: " + e.getMessage()); }
        try { withdraw("AZ999", 10.0); }
        catch (Exception e) { System.out.println("ERROR: " + e.getMessage()); }
        System.out.println("\nHistory"); for (String record : history) System.out.println(record);
    }
}
