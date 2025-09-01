/*What happens when you try to access element 9 of a 7-element array?

public class MyClass {
public static void main(String args[]){
int myArray[] = new int[7];
// trying to access element 9
System.out.println(myArray[9]);
System.out.println(“rest of the code”);
}
}
Handle the exception so that code will run to the end.*/

//Assignment 6 Q.no 2

public class Handling{
    public static void main(String []args)
    {
        int myArray[]=new int[7];

        try {
            System.out.print(myArray[5]); //accessing 9 element which is impossible 
        }

        catch(ArrayIndexOutOfBoundsException e) {

            System.out.println("You are accessing more than it capable");
        }

        finally{
            System.out.println("rest of the code");
        }
    }
}

