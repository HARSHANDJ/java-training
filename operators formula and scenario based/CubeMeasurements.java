import java.util.Scanner;

public class CubeMeasurements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the side length: ");
        double side = scanner.nextDouble();
        double surfaceArea = 6 * side * side;
        double volume = side * side * side;
        double totalEdgeLength = 12 * side;
        System.out.println("Surface area of cube = " + surfaceArea);
        System.out.println("Volume of cube = " + volume);
        System.out.println("Total length of all 12 edges = " + totalEdgeLength);
        scanner.close();
    }
}
