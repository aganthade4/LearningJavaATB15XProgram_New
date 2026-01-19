package PK_2_Operators;

public class l_InterviewQuestion_1 {
    public static void main(String[] arg){

        String First_name = "Anup";
        String Last_name = "Ganthade";
        int a = 10;
        int b = 20;

        System.out.println(First_name+Last_name+a+b);       //AnupGanthade1020
        System.out.println(a+b+First_name+Last_name);       //30AnupGanthade
        System.out.println(First_name+Last_name+(a+b));     //AnupGanthade30
    }
}
