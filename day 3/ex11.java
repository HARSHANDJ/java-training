import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long number = input.nextLong();
        if (!((number >= 100 && number <= 999) || (number <= -100 && number >= -999))) {
            System.out.println("Not a three-digit number");
        } else {
            long firstDigit = Math.abs(number) / 100;
            System.out.println(firstDigit % 2 == 0 ? "First digit is even" : "First digit is odd");
        }
    }
}
