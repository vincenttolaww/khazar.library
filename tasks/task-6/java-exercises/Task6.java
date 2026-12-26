import java.util.Arrays;
import java.util.Scanner;

public class Task6 {
    static boolean isPrime(int n) { if (n < 2) return false; for (int i = 2; i * i <= n; i++) if (n % i == 0) return false; return true; }
    static int[] primeFactors(int n) {
        int[] result = new int[32]; int count = 0;
        for (int d = 2; n > 1; d++) while (n % d == 0) { result[count++] = d; n /= d; }
        return Arrays.copyOf(result, count);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); System.out.print("Number: "); int n = sc.nextInt();
        if (n < 2) { System.out.println("Error: number must be 2 or greater."); return; }
        int[] f = primeFactors(n); StringBuilder sb = new StringBuilder();
        for (int i = 0; i < f.length; i++) { if (i > 0) sb.append(" x "); sb.append(f[i]); }
        System.out.println(sb); if (isPrime(n)) System.out.println(n + " is prime.");
    }
}
