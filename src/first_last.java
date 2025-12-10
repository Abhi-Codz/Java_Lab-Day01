import java.util.Scanner;
public class first_last {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First Name: ");
        System.out.println("Enter the Last Name: ");

        String first = sc.nextLine();
        String last = sc.nextLine();

        System.out.println("The name: " + last + " " + first);
        sc.close();
    }
}
