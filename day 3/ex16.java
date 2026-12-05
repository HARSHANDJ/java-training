import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long number = input.nextLong();
        System.out.println(number % 2 == 0 && number % 5 == 0 && number % 8 != 0
                ? "Condition is true" : "Condition is false");
    }
}
