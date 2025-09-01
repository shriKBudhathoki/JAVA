/*Construct a class named GenarealCalc with the necessary member data and method as
follows to handle the respective job as listed below
a. Setdata(): to ask user to input any two positive integer
b. Sum(): to calculate sum of the input numbers
c. Difference(): to calculate the difference of the two integer given
d. Product(): to calculate product of both the values
e. DisplayData(): to display all the calculated values with the input numbers in the
proper format*/

//Assignment 4 Q 4

import java.util.Scanner;

class ays{
    int no1,no2,sum,difference,product;

    //method to setdata 
Scanner a=new Scanner(System.in);
    public void Setdata()
    {
    do{
        System.out.println("Enter first positive number:");
        no1=a.nextInt();

        if(no1<=0)
        {
            System.out.println("Number must be postitve. Try Again");
        }
    }while (no1<=0);

do{
        System.out.println("Enter second positive number:");
        no2=a.nextInt();

        if(no2<=0)
        {
            System.out.println("Number must be positive.Try Again");
        }
    }while (no2<=0);
    }
    //method to do difference
    public void Sum()
    {
        sum=no1+no2;
        
    }

    public void Difference()
    {
        difference=no1-no2;
       
    }

    public void Product()
    {
        product=no1*no2;
        
    }

    public void DisplayData()
    {
        System.out.println("Finalizer");
        System.out.println("Summation is "+sum);
        System.out.println("Difference is "+difference);
        System.out.println("Product is "+product);
    }

    public static void main(String []args)
    {
        ays myobj=new ays();
        myobj.Setdata();
        myobj.Sum();
        myobj.Difference();
        myobj.Product();
        myobj.DisplayData();
    }

    
}

