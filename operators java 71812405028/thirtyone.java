import java.util.Scanner;
public class thirtyone {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();


        
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swap: a = " + a + ", b = " + b);
        sc.close();
    }
}

    

