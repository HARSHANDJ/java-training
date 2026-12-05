import java.util.Scanner;

public class KilometersToMeters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the distance in kilometers: ");
        double kilometers = scanner.nextDouble();
        System.out.println("Distance in meters = " + (kilometers * 1000));
        scanner.close();
    }
}
