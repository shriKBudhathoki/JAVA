/*Create a Class name Student. Declare a variable studentName as String. Create another
class School which extends the class Student and declare a variable schoolName. Add a
main function to class School. In the main function set the variables of both class and
display them as (Alex studies in NCCM) where „Alex‟ and „NCCM are the variables.
Hint:
public static void main(){
School school=new School();
school.schoolName=”NCCM”;
school.studentName=”Alex”;
System.out.println(studentName+“ studies in ”+schoolName)
}
a. In the class Student, add a function displayDetails(), inside the function display
the studentName set previously. Call the function from School class.
b. In School class, create a functon displayDetails(), inside the function display the
schoolName set previously. Now call both the function. Hint: Use super to call
the function of parent.*/


// Assignment 5 

class student{      //creating parent 
 String studentName;        //declare var

 public void displayDetails()   //show the student name
 {
    System.out.println("Student Name "+studentName);
 }
}

class schooll extends student {         //adding the value of parent to child like property 
    String schoolName;                    //declare the varaible

    public void displayDetails()            // show the school name 
    {
        System.out.println("School Name "+schoolName); // fetching one 
        super.displayDetails();                 // fetching the property of parent      (fetching two)

    }

    public static void main(String []args)      //creating main function in class 
    {
        schooll myobj = new schooll();          //passing value through object

        myobj.studentName="Shree Krishna Budhathoki";       //namme passing 
        myobj.schoolName="Universal College";              //school name passing

        System.out.println(myobj.studentName+" studies in "+myobj.schoolName);          //both inherit output
        myobj.displayDetails();     //calling the function fetching 
    }
}