import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long first = input.nextLong();
        long second = input.nextLong();
        System.out.println((first % 2 == second % 2) ? "Sum is even" : "Sum is odd");
    }
}
