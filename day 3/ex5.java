import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long number = input.nextLong();
        System.out.println((number >= 100 && number <= 999) || (number <= -100 && number >= -999)
                ? "Three-digit number" : "Not a three-digit number");
    }
}
