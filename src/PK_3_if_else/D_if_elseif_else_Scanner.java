package PK_3_if_else;

import java.util.Scanner;

public class D_if_elseif_else_Scanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Age:");
        int age = scanner.nextInt();

        System.out.println("Enter Name:");
        String name = scanner.next();

        if (age > 34) {
            System.out.println("age>34");
        } else if (age < 34) {
            System.out.println("age<34");
        } else {
            System.out.println("age==34");              //age==34
        }

        scanner.close();
    }
}
