import java.util.Scanner;

public class ex8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long number = input.nextLong();
        long lastDigit = Math.abs(number % 10);
        System.out.println(lastDigit % 3 == 0 ? "Last digit is divisible by 3" : "Last digit is not divisible by 3");
    }
}
