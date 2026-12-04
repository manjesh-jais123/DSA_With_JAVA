package if_else;

import java.util.Scanner;

public class divisibleby5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = input.nextInt();
        if(num%5==0) {
            System.out.println("The number is divisible by 5 " + num);
        }
        else{
            System.out.println("The number is not divisible by 5 " + num);
        }
    }
}
