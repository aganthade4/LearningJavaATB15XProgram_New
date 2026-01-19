package PK_2_Operators;

public class R_Increment_Decriment {
    public static void main(String[] args){

//      Example 1 : PRE Increment

        int a = 10;
        int b =++a;
        System.out.println(a);      //11
        System.out.println(b);      //11

//       Example 2 : POST Increment

        int a1 = 10;
        int b1 =a++;
        System.out.println(a1);      //10
        System.out.println(b1);      //11

//      Example 3

        int a3 = 9;
        int result = ++a3;
        System.out.println(a3);         //10
        System.out.println(result);     //10

//        Example 4

        int a4 = 9;
        int result1 = a4++;
        System.out.println(a4);
        System.out.println(result1);

//        Example 5

        int a5 = 10;
        System.out.println(a5++ + a5);      //21

//        Example 6

        int a6 = 10;
        System.out.println(a6++ + ++a6);      //22
        System.out.println(a6);               //12

//        Example 7

        int a7 = 10;
        System.out.println(++a7 + ++a7);      //23
        System.out.println(a7);               //12

//        Example 8
        int c = 10;
        int rest_post = c--;
        System.out.println(rest_post);        //10
        System.out.println(c);                //9

//        Example 8
        int c1 = 10;
        int rest_post1 = --c1;
        System.out.println(rest_post1);        //9
        System.out.println(c1);                //9

//        Example 9
        int g = 10;
        System.out.println(g++ +g++ +g++);      //33










    }
}
