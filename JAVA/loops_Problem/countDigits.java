package loops_Problem.java;
import java.util.Scanner;
public class countDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int ans = 0;
        while(n>0){
            n=n/10;
            ans++;
        }
        System.out.println("Number of b"+ans);
    }
}
