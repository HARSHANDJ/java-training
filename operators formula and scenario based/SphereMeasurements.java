import java.util.Scanner;

public class SphereMeasurements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the radius: ");
        double radius = scanner.nextDouble();
        double surfaceArea = 4 * Math.PI * radius * radius;
        double volume = (4.0 / 3) * Math.PI * radius * radius * radius;
        System.out.println("Surface area of sphere = " + surfaceArea);
        System.out.println("Volume of sphere = " + volume);
        scanner.close();
    }
}
