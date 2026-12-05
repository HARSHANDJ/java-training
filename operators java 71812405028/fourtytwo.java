import java.util.Scanner;

public class fourtytwo {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        // Must be greater than 0 and (num & (num - 1)) must equal 0
        boolean isPowerOfTwo = (num > 0) && ((num & (num - 1)) == 0);
        
        if (isPowerOfTwo) {
            System.out.println(num + " is a power of 2.");
        } else {
            System.out.println(num + " is NOT a power of 2.");
        }
        sc.close();
    }
    
}
