/*Create an interface Shape which has methods get_data() and display_area(). Create two
classe Triangle and circle which implements this interface. Define the instance variables
of these classes as per requirement in class itself. Create some instances of Triangle and
demonstrate interface implementation by classes.*/


//Assignment 5 Q.6

import java.util.Scanner;
interface Shape {
    void get_data();
    void  display_area();

     
}

class Triangle implements Shape{

Scanner a = new Scanner(System.in);

 private double base;
 private double height;
    //giving the data of triangle
              public void get_data()  
              {

                System.out.println("Enter the base of Triangle");
              base=a.nextDouble();
                

                System.out.println("Enter the height of Triangle");
                height=a.nextDouble();

              }

              //now showing the display the triangle area

              public void display_area()
              {
                double  area = 0.5 * base * height;
                System.out.println("The area of the triangle is "+ area + "\n");
              }
}

class Circle implements Shape 
{
    Scanner a = new Scanner(System.in);
        private double radius;

    
        //geting the value of the circle

        public void get_data()
        {
            System.out.println("Enter the radius of the circle");
             radius =a.nextDouble();
        }

        //Showing to display

        public void  display_area()
        {
            double area = Math.PI * radius * radius;
            System.out.println("The area of the circle is "+ area + "area" +"\n");
        }
}

public class Demo{
    
    public static void main(String args[])
    {
        

        Circle myobj=new Circle();
        myobj.get_data();
        myobj.display_area();
        
        Triangle objmy= new Triangle();
        objmy.get_data();
        objmy.display_area();
 
        }

}


