package PK_2_Operators;

public class N_TypeCasting {
    public static void main(String[] args) {
        int course = 100;
        float NSRT_GST = 18.45F;

//       int total = course+ NSRT_GST;
//        System.out.println("Total is "+total);      //incompatible types: possible lossy conversion from float to int

        int total2 = course+(int)NSRT_GST;
        System.out.println("Total is "+total2);        //Total is 118

        float total3 = course+NSRT_GST;
        System.out.println("Total is "+total3);         //Total is 118.45       widening- Implicit

        float total4 = (float)course+NSRT_GST;
        System.out.println("Total is "+total4);         //Total is 118.45       widening-Explicit
    }
}
