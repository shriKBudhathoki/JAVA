/*Create a class, write two method of same name, one method should pass two integer argument and the second method to pass three integer arguments. Both the function should return the sum 
of the numbers. From the main class call both and function and demonstrate method overloading in java.*/

//Method oveerloading Assingment 4 Q.7

class kew{

int sum;
    public int sum( int a, int b) //using int instead of void cuz data must return from the main
    {
       return a+b; //using return keyword

    
    }

    public int sum(int c, int d, int e)
    {
       return c+d+e;
       
    }
}

public class ipo{
    public static void main(String []args)
    {
        kew myobj=new kew();
       int result1 = myobj.sum(55,10);
       int result2 = myobj.sum(59,10,20); //using return type method overloading

       System.out.println("The summation of first is "+result1);
        System.out.println("The summation of second is "+result2);
        System.out.println("Program run sucessfully");
    }
}