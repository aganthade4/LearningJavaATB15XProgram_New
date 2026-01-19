package PK_3_if_else;

import java.util.Scanner;

public class B_if_else_scanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Age:");
        int age = scanner.nextInt();

        if( age > 18){
            System.out.println("Hi");
        } else
            {
            System.out.println("Bye");
            }
    }
}
