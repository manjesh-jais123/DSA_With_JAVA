package if_else;

import java.util.Scanner;

public class FourDigitNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = input.nextInt();

        if(number > 999 && number<1000)
            System.out.println("4 Digit Num");
        else System.out.println("not a 4 digit number");

    }
}
