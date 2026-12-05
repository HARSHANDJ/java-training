import java.util.Scanner;

public class PriceAfterDiscount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the original price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter the discount percentage: ");
        double discountPercentage = scanner.nextDouble();
        double finalPrice = price - price * discountPercentage / 100;
        System.out.println("Price after discount = " + finalPrice);
        scanner.close();
    }
}
