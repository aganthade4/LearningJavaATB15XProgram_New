package PK_2_Operators;

public class O_TerneryOperators {
    public static void main(String[] args) {

        int age = 19;

        String CanAnupGoToGoa = age > 18 ? "Yes" : "No";
        System.out.println(CanAnupGoToGoa);                         //Yes

        int number = 5;

        String result = number>0 ? "+ve" : "-ve";
        System.out.println(result);                                 //+ve

        int a = 10;

        boolean result1 = a>10 ? true : false;                      //false
        System.out.println(result1);
    }
}
