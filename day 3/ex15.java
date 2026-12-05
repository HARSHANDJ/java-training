import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long number = input.nextLong();
        System.out.println(number % 3 == 0 || number % 7 == 0
                ? "Divisible by 3 or 7" : "Not divisible by 3 or 7");
    }
}
