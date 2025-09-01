/*Create a class with a default constructor, inside the constructor input two numbers from

user and display their sum, call the constructor from main method.*/


//Assignment 4 Q no 6

import java.util.Scanner;

class defaultconstructor {

// inside constructor meaning inside all calculation and input and output at once 

//constructor who call itself and run when obj is created 
defaultconstructor () {
    double num1,num2,sum;
    Scanner a=new Scanner (System.in);

    //taking input 
    System.out.println("Enter a 1st no");
    num1 = a.nextDouble();

    System.out.println("Enter a 2nd no");
    num2 =a.nextDouble();

    sum=num1+num2;

    System.out.println("The Summation is = "+sum);
}
}

public class calcu{
    public static void main(String []args)
    {
        defaultconstructor myobj= new defaultconstructor();
    }
}