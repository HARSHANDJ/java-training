import java.util.Scanner;

public class PerimeterOfSquare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the side length: ");
        double side = scanner.nextDouble();
        System.out.println("Perimeter of square = " + (4 * side));
        scanner.close();
    }
}
