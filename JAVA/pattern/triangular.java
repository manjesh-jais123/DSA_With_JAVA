package pattern.java;
import java.util.Scanner;
public class triangular {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                if(j<=i)

                System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
//
//2nd method
//
//        for (int i = 1; i <= r; i++) {
//        for (int j = 1; j <= j; j++) {
//
//
//        System.out.print("*");
//                else
//                        System.out.print(" ");

      /*
                    ****
                     ***
                      **
                       *
                      change if condation only
                      if(i>=j)

         */
