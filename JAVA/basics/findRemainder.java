package basics.java;
import java.util.Scanner;
public class findRemainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter divident: ");
        int div = sc.nextInt();
        System.out.print("Enter divisor: ");
        int divs = sc.nextInt();
        int q = div/divs;
        int reminder = div-(divs*q);
        System.out.println(reminder);
    }
}
