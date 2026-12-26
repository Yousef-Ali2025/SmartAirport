package smartairport.menu;

import java.util.Scanner;

public class Input{
    static Scanner sc = new Scanner(System.in);

    public static int number(String instruction){
        while(true){
            System.out.print(instruction);
            String input = sc.nextLine();
            try{
                return Integer.parseInt(input);
            } catch (NumberFormatException e){
                System.out.println("Wrong input!");
            }
        }
    }

    public static String text(String instruction){
        System.out.print(instruction);
        return sc.nextLine().trim();
    }

}
