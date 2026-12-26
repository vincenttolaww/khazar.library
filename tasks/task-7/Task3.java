import java.util.HashMap;

public class Task3 {
    private static final HashMap<String, String> phoneBook = new HashMap<>();
    public static String findPhone(String name) {
        if (!phoneBook.containsKey(name)) throw new IllegalArgumentException("Contact not found: " + name);
        return phoneBook.get(name);
    }
    public static void main(String[] args) {
        phoneBook.put("Aysel", "050-123-45-67"); phoneBook.put("Leyla", "050-999-88-77");
        phoneBook.put("Samir", "055-111-22-33"); phoneBook.put("Nigar", "070-444-55-66");
        try { System.out.println("Aysel: " + findPhone("Aysel")); System.out.println(findPhone("Murad")); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }
    }
}
