/*Create an abstract class Shape, inside the class create an abstract method draw(). Create
two class Circle and Rectangle extending class Shape, in the class Circle and Rectangle
override the function draw(). In class Circle, the draw function should display “Circle
Drawn” and in the class Rectangle, the function should display “Rectangle Drawn”.
Create another class Geometry which contains the main function, from the main function
create instances of the two class Circle and Rectangle and call the method draw().*/

//Assignment 5 Q no 3  

abstract class Shape {
    abstract void draw();
}
    class Circle extends Shape  {
                @Override 

                void draw ()
                {
                    System.out.println("Circle Drawn");
                }
    }

class Rectangele extends Shape{

        @Override
        
        void draw()
        {
            System.out.println("Rectangle Drawn");
        }

}

public class Geometry {
    public static void main (String []args)
    {
        Circle myobj = new Circle();
        myobj.draw();

        Rectangele myob=new Rectangele();
        myob.draw();
        
    }


}