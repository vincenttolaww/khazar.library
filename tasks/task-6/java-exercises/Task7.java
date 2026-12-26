public class Task7 {
    static double studentAverage(int[][] s, int row) { int sum = 0; for (int value : s[row]) sum += value; return (double) sum / s[row].length; }
    static double subjectAverage(int[][] s, int col) { int sum = 0; for (int[] row : s) sum += row[col]; return (double) sum / s.length; }
    public static void main(String[] args) {
        int[][] scores = {{90, 80, 83}, {70, 75, 70}, {95, 90, 85}, {65, 60, 70}};
        int best = 0; System.out.print("Student averages:");
        for (int i = 0; i < scores.length; i++) { double avg = studentAverage(scores, i); System.out.printf(" %.1f", avg); if (avg > studentAverage(scores, best)) best = i; }
        int hardest = 0; System.out.print("\nSubject averages:");
        for (int j = 0; j < scores[0].length; j++) { double avg = subjectAverage(scores, j); System.out.printf(" %.1f", avg); if (avg < subjectAverage(scores, hardest)) hardest = j; }
        System.out.println("\nBest student: " + (best + 1)); System.out.println("Hardest subject: " + (hardest + 1));
    }
}
