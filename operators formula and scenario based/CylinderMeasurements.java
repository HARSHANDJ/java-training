import java.util.Scanner;

public class CylinderMeasurements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the radius: ");
        double radius = scanner.nextDouble();
        System.out.print("Enter the height: ");
        double height = scanner.nextDouble();
        double surfaceArea = 2 * Math.PI * radius * (radius + height);
        double volume = Math.PI * radius * radius * height;
        System.out.println("Total surface area of cylinder = " + surfaceArea);
        System.out.println("Volume of cylinder = " + volume);
        scanner.close();
    }
}
