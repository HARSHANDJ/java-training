import java.util.Scanner;

public class CircumferenceOfCircle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the radius: ");
        double radius = scanner.nextDouble();
        System.out.println("Circumference of circle = " + (2 * Math.PI * radius));
        scanner.close();
    }
}
