import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long first = input.nextLong();
        long second = input.nextLong();
        long third = input.nextLong();
        System.out.println("Greatest: " + Math.max(first, Math.max(second, third)));
    }
}
