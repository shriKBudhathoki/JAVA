
import java.util.Scanner;

interface Calculate{
    int add (int x,int y);
    int diff(int x,int y);
}

class add implements Calculate{
    public int add(int x,int y)
    {
        Scanner n=new Scanner (System.in);
        System.out.println("Enter a number");
        x=n.nextInt();
        System.out.println("Enter a number");
        y=n.nextInt();

        int sum=x+y;
        System.out.println("Summation is"+sum);
        return sum;      

    }

    public int diff(int x,int y)
    {
        return 0;
    }
}

class diff implements Calculate{
    public int diff(int x,int y)
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter a number");
        x=a.nextInt();
        System.out.println("Enter a number");
        y=a.nextInt();

        int difference=x-y;
        System.out.println("Difference"+difference);
        return difference;
        
        
    }

    public int add(int x,int y)
    {
        return 0;
    }
}

public class Inter{
    public static void main(String []args)
    {
        add ad=new add();
        diff da=new diff();

        ad.add(0,0);
        da.diff(0,0);
    }
}