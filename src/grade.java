// 2. Aim of the program:  Write a program:
// To print the corresponding grade for the given mark using if - else statement in Java.

import java.util.Scanner;
public class grade {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks: ");

        int marks = sc.nextInt();

        if(marks >= 90){
            System.out.println("The Grade is: O");
        }
        else if(marks >= 80){
            System.out.println("The Grade is: E");
        }
        else if(marks >= 70){
            System.out.println("The Grade is: A");
        }
        else if(marks >= 60) {
            System.out.println("The Grade is: B");
        }
        else if(marks >= 50){
            System.out.println("The Grade is: C");
        }
        else{
            System.out.println("Fail");
        }

        sc.close();
    }
}
