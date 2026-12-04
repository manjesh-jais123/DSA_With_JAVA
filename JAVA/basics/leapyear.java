package basics.java;
import java.util.Scanner;
public class leapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if (year % 400 == 0) {
            System.out.println("Leap Year");
        } else if (year % 4 == 0 & year % 100 != 0) {
            System.out.println("Leap Year");
        } else
            System.out.println("Not a Leap Year");
    }

    public static class sumofDigit {
        public static void main(String[] args) {
            System.out.println("Enter a number: ");
        }
    }
}