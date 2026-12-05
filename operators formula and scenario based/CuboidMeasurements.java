import java.util.Scanner;

public class CuboidMeasurements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length: ");
        double length = scanner.nextDouble();
        System.out.print("Enter the width: ");
        double width = scanner.nextDouble();
        System.out.print("Enter the height: ");
        double height = scanner.nextDouble();
        double surfaceArea = 2 * (length * width + length * height + width * height);
        double volume = length * width * height;
        System.out.println("Surface area of cuboid = " + surfaceArea);
        System.out.println("Volume of cuboid = " + volume);
        scanner.close();
    }
}
