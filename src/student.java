// 1. Aim of the program:
// Write a program to print your name, roll no, section and branch in separate lines.

import java.util.Scanner;
public class student {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Name: ");
        System.out.println("Enter your roll number: ");
        System.out.println("Enter your Section: ");
        System.out.println("Enter your branch: ");

        String stud_name = sc.nextLine();
        System.out.println("Student name: " + stud_name);

        int stud_roll = sc.nextInt();
        System.out.println("Student roll number: " + stud_roll);

        int stud_section = sc.nextInt();
        System.out.println("Student section: " + stud_section);

        String stud_branch = sc.nextLine();
        System.out.println("Enter the branch name: " + stud_branch);

        sc.close();
    }
}