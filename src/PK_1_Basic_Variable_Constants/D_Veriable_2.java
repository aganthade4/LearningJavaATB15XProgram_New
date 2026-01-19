package PK_1_Basic_Variable_Constants;

public class D_Veriable_2 {
    public static void main(String[] args){

        byte b=10;
        short s= 11;
        int i= 12;
        char c= 'A';
        char c1='@';
        char c2= '_';
        long phone = 9876543210l;
        long phone1 = 9876543210L;
        float f = 1.136f;
        float f1 = 6.35F;
        double d = 1.2345678966455;
        char c3 = 10;
        int i1 = 10;
        int i2 = 10;


        System.out.println(b);      //10
        System.out.println(s);      //11
        System.out.println(c);      //A
        System.out.println(c1);     //@
        System.out.println(c2);     //_
        System.out.println(phone);  //9876543210
        System.out.println(phone1); //9876543210
        System.out.println(f);      //1.136
        System.out.println(f1);     //6.35
        System.out.println(d);      //1.2345678966455
        System.out.println(c3);     // blank

        System.out.println("Value i1 X i2"+" = "+i1*i2);   //Value i1 X i2 = 100

        System.out.print("Value i1 X i2"+" = "+i1*i2);
        System.out.print("Value i1 X i2"+" = "+i1*i2);      //Value i1 X i2 = 100Value i1 X i2 = 100

        System.out.printf("formating the i1 = %d and i2 = %d",i1,i2); // formating the i1 = 10 and i2 = 10

    }
}
