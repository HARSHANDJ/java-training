import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long first = input.nextLong();
        long second = input.nextLong();
        System.out.println((first % 2 == second % 2) ? "Difference is even" : "Difference is odd");
    }
}
