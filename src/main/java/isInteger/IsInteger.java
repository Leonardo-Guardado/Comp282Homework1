package isInteger;

import java.util.Scanner;
public class IsInteger {
    public static void main(String[] args)
    {//    Given a string, determine if it is an integer. For example the
        //    string “123” is an integer, but the string “hello” is not.

        Scanner input = new Scanner(System.in);     // Scanner to use for any input
        String a = input.nextLine();                //Getting string
        //
        //    It is an integer if all of the characters in the string are digits.
        //    Return true if it is an integer, or false if it is not.
        //
        try{
            Integer.parseInt(a);
            System.out.println("Is an Integer");
        }                                                   //try and catch statement to catch string without error
        catch (NumberFormatException e){
            System.out.println("Not an integer");
        }
    }
}