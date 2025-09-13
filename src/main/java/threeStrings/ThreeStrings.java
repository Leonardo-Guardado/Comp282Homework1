package threeStrings;
//Write a program that asks the user for three strings.
//
//Then, print out whether the first string
//concatenated to the second string is equal to the
//third string. Here are a few sample program runs:
//
//Sample Program 1:
//
//First string? pepper
//Second string? mint
//Third string? peppermint
//pepper + mint is equal to peppermint!
//Sample Program 2:
//
//First string? go
//Second string? fish
//Third string? donuts
//go + fish is not equal to donuts!

import java.util.Scanner;

public class ThreeStrings {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("First String? ");
        String a = input.nextLine();
        System.out.println();
        System.out.print("Second String? ");
        String b = input.nextLine();
        System.out.println();
        System.out.print("Third String? ");
        String c = input.nextLine();
        System.out.println();

        if(a.concat(b).equals(c)){
            System.out.println(a + " + " + b + " is equal to " + c + "!");
        }
        else{
            System.out.println(a + " + " + b + " is NOT equal to " + c + "!");
        }
        input.close();
    }
}
