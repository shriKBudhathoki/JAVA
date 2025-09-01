/*Create an interface called Calculate which has methods int add(int x, int y) and int diff(int
x, int y) to perform addition and subtraction of numbers passed as arguments. Then
define a class that implements interface calculate.*/


//Assignment 5 Q no 5

interface Calculatorr{
    int add (int x,int y);
    int diff (int x,int y);
}

class Simplecalculator implements Calculatorr{
    @Override

    public int add (int x,int y)
    {
       int result = x+y;
        return result;
    }

    @Override

    public int diff (int x,int y)
    {
        int result=x-y;
        return result;
    }

}

public class Calculator{
    public static void main(String []args)
    {

         System.out.println("The Program Run From Child");

        Simplecalculator mycal=new Simplecalculator();
        System.out.println("Addition "+mycal.add(5,5));
        System.out.println("Difference "+mycal.diff(5,5));

    }
}