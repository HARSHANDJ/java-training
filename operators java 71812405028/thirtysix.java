import java.util.Scanner;

public class thirtysix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        String str = String.valueOf(Math.abs(num));
        int len = str.length();
        int mid = len / 2;

        if (len % 2 == 1) {

            System.out.println("Middle digit: " + str.charAt(mid));
        } else {
            // Even number of digits: 2 middle digits
            System.out.println("Middle digits: " + str.charAt(mid - 1) + " and " + str.charAt(mid));
        }
        sc.close();
    }
    
}
