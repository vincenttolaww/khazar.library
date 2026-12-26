public class Task5 {
    public static void main(String[] args) {
        String name = "Laptop";
        int quantity = 5;
        double unitPrice = 1250.99;
        boolean inStock = true;

        int seconds = 4000;
        int minutes = seconds / 60;
        int hours = minutes / 60;

        double celsius = 10;
        double fahrenheit = celsius * 9 / 5 + 32;

        System.out.println("Name: " + name);
        System.out.println("Quantity: " + quantity);
        System.out.println("Unit price: " + unitPrice);
        System.out.println("In stock: " + inStock);
        System.out.println("Time: " + hours + " hours, " + (minutes % 60) + " minutes");
        System.out.println("(int) 7.9 = " + (int) 7.9);
        System.out.println("Math.round(7.9) = " + Math.round(7.9));

        byte b = (byte) 130;
        System.out.println("(byte) 130 = " + b);
        System.out.println("10 - 2 * 3 + 8 / 4 % 3 = " + (10 - 2 * 3 + 8 / 4 % 3));
        System.out.println(celsius + "°C = " + fahrenheit + "°F");
    }
}
