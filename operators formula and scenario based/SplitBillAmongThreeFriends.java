import java.util.Scanner;

public class SplitBillAmongThreeFriends {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the total bill amount: ");
        double totalBill = scanner.nextDouble();
        System.out.printf("Each friend pays: %.2f%n", totalBill / 3);
        scanner.close();
    }
}
