package PK_2_Operators;

public class Q_CLI_Command_Line_args {
    public static void main(String[] args) {


        String age_input_string=args[0];
        System.out.println("age_input_string="+age_input_string);           //age_input_string=25
        System.out.println(age_input_string instanceof String);             //true

        int age_input_int = Integer.parseInt(age_input_string);

        String result = (age_input_int<18) ? "Minor" : (age_input_int<=60) ? "Adult" : "Sr citizen";
        System.out.println(result);                                                                     //Adult

    }
}
