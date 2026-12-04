package loops_Problem.java;
import java.sql.SQLOutput;
import java.util.Scanner;
public class areseToPowerb {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number of a:");
        int a= sc.nextInt();
        System.out.println("Enter the number of b:");
        int b= sc.nextInt();
        int ans = 1;
        for (int i = 1; i <=b; i++) {
            ans *= a;
        }
        System.out.println("A rese to the power is " + ans);
    }
}
