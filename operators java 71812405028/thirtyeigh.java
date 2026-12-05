import java.util.Scanner;

public class thirtyeigh {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double num = scanner.nextDouble();

        double square = num * num;
        System.out.println("Square of " + num + " is: " + square);

        scanner.close();
    }
    
}
