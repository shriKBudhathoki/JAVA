/*Create a Java program that takes two integer inputs from the user and divides the first
number by the second. Implement exception handling to catch and handle any
ArithmeticException that occurs when attempting to divide by zero.*/

//Assignment 6 Q no 1

import java.util.Scanner;
public class Divider{
    public static void main(String []args)
    {
        Scanner a=new Scanner (System.in);
        int c,d;

        System.out.println("Enter the first no");
        c=a.nextInt();

        System.out.println("Enter the second no");
        d=a.nextInt();

            try {
                int result=c/d;
                System.out.println("This is the divisible value "+result);
            }

            catch (ArithmeticException e)
            {
                System.out.println("Program found Exception");
            }

            finally {
                System.out.println("Program run after the Exception Handling");
            }



    }
}