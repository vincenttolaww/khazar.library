import java.util.HashMap;

public class Task4 {
    public static void main(String[] args) {
        String sentence = "java is fun and java is powerful";
        if (sentence == null || sentence.trim().isEmpty()) throw new IllegalArgumentException("Invalid string");
        HashMap<String, Integer> wordCount = new HashMap<>();
        for (String word : sentence.split(" ")) wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        wordCount.forEach((key, value) -> System.out.println(key + " -> " + value));
    }
}
