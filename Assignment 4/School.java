/*Create a class Student.java. Declare variables roll number, name, agie. Wrte a function
inside the class to display the roll number, name , age of a student,name the function
‘displayDetails()’. Create another class School.java, in School.java write main method,
inside main method create and object of Student class, take roll number, name , age
from the user and set it to the object of Student, call the function ‘displayDetails()’ to
display the detials.*/

//Assingment 4 Q.no 9
import java.util.Scanner;
class School{
    public static void main(String []args)
    {
        Scanner a=new Scanner (System.in);
        Student stu=new Student();

        System.out.println("Enter a name");
        stu.name=a.nextLine();

        System.out.println("Enter a roll no");
        stu.roll=a.nextInt();

        System.out.println("Enter a age");
        stu.age=a.nextInt();

            System.out.println("Using Instance Variable");
            stu.displayDetatils(); 

                //Q no 10 
            System.out.println("Using Parameter Method");
            stu.displayDetatils("Shree Krishna Budhathoki",20,800003);
        System.out.println("The system running perfectly");
    }
}

/*In this program we can use both property whith parallel method*/

/*in Student.java to display the details from user. From main function call
the function, hence demonstrating method overloading*/



