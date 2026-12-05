import java.util.Scanner;

public class AreaOfSquare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the side length: ");
        double side = scanner.nextDouble();
        System.out.println("Area of square = " + (side * side));
        scanner.close();
    }
}
