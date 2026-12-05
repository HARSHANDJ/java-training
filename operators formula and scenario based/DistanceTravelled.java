import java.util.Scanner;

public class DistanceTravelled {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the speed: ");
        double speed = scanner.nextDouble();
        System.out.print("Enter the travel time: ");
        double time = scanner.nextDouble();
        System.out.println("Distance travelled = " + (speed * time));
        scanner.close();
    }
}
