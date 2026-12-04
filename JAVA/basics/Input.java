package basics.java;
import java.util.Scanner;
public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an radious: ");
        int rad = sc.nextInt();
        double pi = 3.14;
        double a = pi * rad * rad;
        System.out.println("The area is " +a);
    }
}
