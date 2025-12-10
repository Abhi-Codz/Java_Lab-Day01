// 4. Aim of the program :
// Program to check a user entered number is palindrome or not.

import java.util.Scanner;
public class palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");

        int num = sc.nextInt();
        int ori = num;
        int rev = 0;

        while(num > 0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }

        if(ori == rev){
            System.out.println("Palindrome: ");
        }
        else{
            System.out.println("Not Palindrome: ");
        }

        sc.close();
    }
}
