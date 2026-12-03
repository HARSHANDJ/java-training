import java.util.Scanner;
public class octaltoint {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER AN OCTAL number");
        String n = sc.nextLine();
        int ss = Integer.parseInt(n,8);
        System.out.println("the integr number is:"+ss);
        sc.close();
        
    }
    
}
