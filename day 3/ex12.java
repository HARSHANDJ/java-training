import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long number = input.nextLong();
        long lastDigit = Math.abs(number % 10);
        System.out.println(lastDigit % 2 == 0 ? "Last digit is even" : "Last digit is odd");
    }
}
