import java.util.Scanner;

public class MinutesToSeconds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of minutes: ");
        double minutes = scanner.nextDouble();
        System.out.println("Seconds = " + (minutes * 60));
        scanner.close();
    }
}
