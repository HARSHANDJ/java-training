import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long number = input.nextLong();
        System.out.println(number % 3 == 0 && number % 5 == 0
                ? "Divisible by both 3 and 5" : "Not divisible by both 3 and 5");
    }
}
