/*Make class “rectangle” with attribute length and breadth. The class contains methods
compute Area and displayArea. Write a program with main method that creates two
objects of Rectangle class and find their areas and display area of larger rectangle.*/

//Assignment 4 Q.5

import java.util.Scanner; //import scanner

class Rectangle //class one
{
    double length,breadth,area; //empty place

Scanner o= new Scanner (System.in); //taking input

    public void inputdata() //input process 1
    {
        System.out.println("Enter a length");
        length=o.nextDouble();

        System.out.println("Enter a breadth");
        breadth=o.nextDouble();

    }

    public void Calculation() //calculation of input
    {
        area=length*breadth; 
    }

    public void displayArea()   //display the result
    {     
        System.out.println("Area of rectangle is=" +area);
    }
}

    public class main //main class
    {
            public static void main(String []args)
            {
                Rectangle r1=new Rectangle(); //rectangle one
                Rectangle r2=new Rectangle(); //rectangle two for seperate calculation

                System.out.println("Rectangle one"); //take value rectangle one
                r1.inputdata();
                r1.Calculation();

                System.out.println("Rectangle Second"); //take value rectangle second
                r2.inputdata();
                r2.Calculation();

                System.out.println("Result"); //show the result all
                r1.displayArea();
                r2.displayArea();

                if(r1.area>r2.area) //compare 
                {
                    System.out.println("Rectangle one is greather "+r1.area);
                }
                else if (r2.area>r1.area)
                {
                    System.out.println("Rectanle second is greather "+r2.area);
                }
                else{
                    System.out.println("Both are equal");
                }
                
            }
    }
