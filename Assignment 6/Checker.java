/*Write a program that take number inputs from user, if the user inputs any other value than
number then alert the user “Invalid Number”, make use of exception handling that catches
if invalid input is given.*/


//Assignment 6 Q no 3
import java.util.Scanner;
import java.util.InputMismatchException; //InputMismatchException is thrown by Scanner.nextInt() when the input doesn't match an integer format.
public class Checker{
    public static void main(String []args)
    {
        Scanner n=new Scanner (System.in);
        int a;

        try{
            System.out.println("Enter the input");
            a=n.nextInt();

            System.out.println("Number is "+a);
        }

        catch(InputMismatchException e){
                System.out.println("Invalid Input");
        }

        finally {
            System.out.println("Try Again");
            n.close(); // Clear the invalid input from scanner
        }
    }
}