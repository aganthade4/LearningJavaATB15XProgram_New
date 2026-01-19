package PK_3_if_else;

public class A_if_else_1 {
    public static void main(String[] args) {
        System.out.println("Enter the age via the CLI options\n");
        int age = Integer.parseInt(args[0]);

        if (age > 18) {
            System.out.println("You can Vote.");

        }else {
            System.out.println("You can't Vote.");                  //You can't Vote.
        }

    }
}
