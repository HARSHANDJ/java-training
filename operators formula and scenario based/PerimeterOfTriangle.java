import java.util.Scanner;

public class PerimeterOfTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first side: ");
        double firstSide = scanner.nextDouble();
        System.out.print("Enter the second side: ");
        double secondSide = scanner.nextDouble();
        System.out.print("Enter the third side: ");
        double thirdSide = scanner.nextDouble();
        System.out.println("Perimeter of triangle = " + (firstSide + secondSide + thirdSide));
        scanner.close();
    }
}
