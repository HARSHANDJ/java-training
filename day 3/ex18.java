import java.util.Scanner;

public class ex18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long number = input.nextLong();
        if (number >= -9 && number <= 9) {
            System.out.println("Single-digit number");
        } else if ((number >= -99 && number <= -10) || (number >= 10 && number <= 99)) {
            System.out.println("Two-digit number");
        } else if ((number >= -999 && number <= -100) || (number >= 100 && number <= 999)) {
            System.out.println("Three-digit number");
        } else {
            System.out.println("More than three digits");
        }
    }
}
