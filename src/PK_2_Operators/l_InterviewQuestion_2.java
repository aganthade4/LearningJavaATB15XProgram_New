package PK_2_Operators;

public class l_InterviewQuestion_2 {
    public static void main(String[] args) {

        System.out.println(10==10);          //true
        System.out.println(10==11);         //false

        System.out.println(!(10>12));       //true

        System.out.println(true || true);   //true

        int balaji_Salary = 12;

        System.out.println(!(balaji_Salary>10 || balaji_Salary<5));     //true

        int a = 10;
        boolean b = (10==11);
        System.out.println(b);              //false

        char a1 = 'A';
        char a2 = 'B';
        System.out.println(a1);     //a
        System.out.println(a2);     //b
        System.out.println(a1+a2);  //131
        System.out.println(a1-a2);  //-1

        System.out.println('A'==65);    //true

        short s = 10;
        char c = 'A';
        System.out.println(c+s);        //75

    }
}
