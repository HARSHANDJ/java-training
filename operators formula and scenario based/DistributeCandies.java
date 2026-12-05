import java.util.Scanner;

public class DistributeCandies {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of candies: ");
        int candies = scanner.nextInt();
        System.out.print("Enter the number of people: ");
        int people = scanner.nextInt();
        if (people <= 0) {
            System.out.println("The number of people must be greater than zero.");
        } else {
            System.out.println("Candies per person = " + (candies / people));
            System.out.println("Candies left over = " + (candies % people));
        }
        scanner.close();
    }
}
