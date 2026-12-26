public class Task4 {
    public static void main(String[] args) {
        String[] names = {"Notebook", "Backpack", "Calculator", "Pen", "Folder"};
        double[] prices = {3.50, 45.00, 25.50, 1.50, 4.75};
        int[] qty = {4, 1, 1, 10, 4};
        double subtotal = 0;
        System.out.printf("%-12s %8s %5s %9s%n", "Item", "Price", "Qty", "Total");
        for (int i = 0; i < names.length; i++) {
            double line = prices[i] * qty[i]; subtotal += line;
            System.out.printf("%-12s %8.2f %5d %9.2f%n", names[i], prices[i], qty[i], line);
        }
        double discount = subtotal > 100 ? subtotal * 0.10 : 0;
        System.out.printf("%nSubtotal: %.2f%n", subtotal);
        if (discount > 0) System.out.printf("Discount (10%%): -%.2f%n", discount);
        System.out.printf("Total: %.2f%n", subtotal - discount);
    }
}
