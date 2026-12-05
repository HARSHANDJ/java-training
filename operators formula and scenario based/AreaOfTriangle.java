import java.util.Scanner;

public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the base: ");
        double base = scanner.nextDouble();
        System.out.print("Enter the height: ");
        double height = scanner.nextDouble();
        System.out.println("Area of triangle = " + (base * height / 2));
        scanner.close();
    }
}
