public class Task6 {
    static double toFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public static void main(String[] args) {
        System.out.printf("%5s %8s%n", "C", "F");
        for (int celsius = -20; celsius <= 40; celsius += 5) {
            System.out.printf("%5d %8.1f%n", celsius, toFahrenheit(celsius));
        }
    }
}
