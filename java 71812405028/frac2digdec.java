import java.util.Scanner;

public class frac2digdec {
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a  fractional number");
        double n = sc.nextDouble();
        System.out.printf("The fractonal number is:%.2f",n);
        sc.close(); 
    
}
}
