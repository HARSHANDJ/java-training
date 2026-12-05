import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long first = input.nextLong();
        long second = input.nextLong();
        System.out.println(Math.abs(first % 10) == Math.abs(second % 10)
                ? "Same last digit" : "Different last digits");
    }
}
