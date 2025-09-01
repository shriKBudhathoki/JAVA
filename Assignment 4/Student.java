/*Create a class Student.java. Declare variables roll number, name, agie. Wrte a function
inside the class to display the roll number, name , age of a student,name the function
‘displayDetails()’. Create another class School.java, in School.java write main method,
inside main method create and object of Student class, take roll number, name , age
from the user and set it to the object of Student, call the function ‘displayDetails()’ to
display the detials.*/

//Assingment 4 Q.no 9 

class Student1{

    int roll,age;
    String name;

    public void displayDetatils() //using instance variable
    {
        System.out.println("**--Student Details Using Variables--**");
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);
        System.out.println("Roll no is "+roll);

    }
//Q no 10
    public void displayDetatils(String name, int age ,int roll) //using parameters

    {
         System.out.println("**--Student Details Using Overloading--**");
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);
        System.out.println("Roll no is "+roll);
    }
}

/*In this program we can use both property whith parallel method*/


/*In question number 3, create another function ‘displayDetails(int rollnumber, String
name, int age)’*/

