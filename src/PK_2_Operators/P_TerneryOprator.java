package PK_2_Operators;

public class P_TerneryOprator {
    public static void main(String[] args) {

//        Example: 1
        int anup_age = 35;
        String result = anup_age>18 ? (anup_age>25 ? "You can drink" : "Yo can not drink") : "No, you can not go to goa";

        System.out.println(result);         //You can drink


//        Example: 2
        int marks= 100;

        String result1 = (marks>= 45) ? "Pass" :  "Fail";
        System.out.println(result1);                        //Pass

//        Example: 3

        int x=10;
        int y=20;

        int max = x>y ? x : y;
        int min = x<y ? x : y;
        System.out.println(max);    //20
        System.out.println(min);    //10

//        Example: 3

        int num = 14;
        String result2 = (num%2==0)? "even number" : "odd number";

        System.out.println(result2);                //even number



//        Example: 4 maximum between three number

        int n1 = 9;
        int n2 = 2;
        int n3 = -11;

        int max1 = (n1>n2) ? (n1>n3 ? n1 : n3) : (n2>n3 ? n2 : n3);
        System.out.println(max1);


    }
}
