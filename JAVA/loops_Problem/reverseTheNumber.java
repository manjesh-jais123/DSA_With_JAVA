package loops_Problem.java;
import java.util.Scanner;
public class reverseTheNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter teh number ");
        int n = s.nextInt();

        int ans = 0;
        while(n>0){
            ans = ans*10 + n%10;
            n= n/10;
        }
        System.out.println("The reversed number is " + ans);
    }
}
