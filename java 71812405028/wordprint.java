import java.util.Scanner;
public class wordprint {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word");
        String w = sc.nextLine();
        System.out.println("the word is:"+w);
        sc.close();
    }
    
}
