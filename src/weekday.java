// 3. Aim of the program:
// Write a program to print the week day for the given day no. of the current month using:
// Switch case statement

import java.util.Scanner;
public class weekday {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the day number: ");

        int day = sc.nextInt();

        switch(day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("The days are weekends");
                break;
            case 7:
                System.out.println("The days are weekends");
            default:
                System.out.println("Invalid day, enter numbers betwixt 1 and 7");
        }
        sc.close();
    }
}
