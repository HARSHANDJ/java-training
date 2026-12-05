import java.util.Scanner;

public class BytesToBits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of bytes: ");
        long bytes = scanner.nextLong();
        System.out.println("Bits = " + (bytes * 8));
        scanner.close();
    }
}
