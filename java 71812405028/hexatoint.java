import java.util.Scanner;

public class hexatoint {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER AN hexadecimal number");
        String n = sc.nextLine();
        int ss = Integer.parseInt(n,166);
        System.out.println("the integr number is:"+ss);
        sc.close();
    }
    
}
