package isDivisible;

//Write a method that returns whether a is divisible by b.
//
//Your method signature should be
//
//public boolean isDivisible(int a, int b)

import java.util.Scanner;

public class IsDivisible {

    public boolean isDivisible(int a, int b){        //Method for boolean isDivisible
        if(a % b == 0) {
            return true;
        }
        else {
            return false;
        }
    }
    //------------------------------------------------------------------------------------------------
    public static void main(String[] args)
    {
        IsDivisible div = new IsDivisible();
        Scanner input = new  Scanner(System.in);
        System.out.println("Give a number for a: ");  //Input for a
        int a = input.nextInt();

        System.out.println("Give a number for b: ");  // input for b
        int b = input.nextInt();

        boolean divisible = div.isDivisible(a,b);

        if (divisible){
            System.out.println("Divisible");          //Print if they are divisible
        }
        else{
            System.out.println("Not Divisible");
        }
        input.close();   //Close Scanner
    }
    //-----------------------------------------------------------------------------------------

}
