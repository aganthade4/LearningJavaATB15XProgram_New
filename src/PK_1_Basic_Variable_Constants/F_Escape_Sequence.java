package PK_1_Basic_Variable_Constants;

public class F_Escape_Sequence {

    public static void main(String[] args){

        char new_line= '\n';
        char new_tab= '\t';
        char back_space = '\b';
        char carriage_return = '\r';

        System.out.println("Anup Ganthade");                    //Anup Ganthade
        System.out.println("Anup"+new_line+"Ganthade");         //Anup
                                                                //Ganthade
        System.out.println("Anup"+new_tab+"Ganthade");          //Anup	Ganthade
        System.out.println("Anup"+back_space+"Ganthade");       //AnuGanthade
        System.out.println("Anup"+carriage_return+"Ganthade");  //Ganthade
    }
}
