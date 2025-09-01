//Exception Handling Practice Done

import java.util.Scanner;
public class exception{
    public  static void main(String []args)
    {
        Scanner a=new Scanner (System.in);

        try{
        System.out.println("Enter a number");
        int num1=a.nextInt();

        System.out.println("Enter a 2nd niumber");
        int num2=a.nextInt();

        int result=num1/num2;
        System.out.println("Result is ="  +result);
        }

        catch (ArithmeticException e){
            System.out.println("Exception Maturally Hadling");
        }
        catch(Exception e)
        {
            System.out.println("Something is Wrong!!!....."+e.getMessage());
        }
        finally
        {
            System.out.println("Sucessfully Run The Code");
        }
        
    }
}