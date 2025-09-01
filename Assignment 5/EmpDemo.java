/*Make a class named Employee with private member variables name, age, and public
functions to set, display and return values of member variables. Then create five objects
of the Employee class, set them and display the name of youngest Employee in the main
function of another class named EmpDemo.*/

//Assinment 5 Q.no  4

class Employee{
    private String name;    //create private members 
    private int age;


//Setter Method aka public function to set cuz using the private function so it is required
public void setName(String name)
{
    this.name=name;
}

public void setAge(int age)
{
    this.age=age;
}

//Getters Method cuz setters method on the way and it take value from the main
public String getName()
{
    return name;
}

public int getAge()
{
    return age;
}

//display the output which is give by main function
public void display() {
    System.out.println("Name: " + name + "\nAge: " + age + "\n");
}
}
//Main Function

public class EmpDemo{
    public static void main(String []args)
    {   
        //object 1
        Employee emp1=new Employee();
        emp1.setName("MD Anas Ansari");
        emp1.setAge(19);
        
        //object 2

        Employee emp2=new Employee();
        emp2.setName("Unish Ratna Sthapit");
        emp2.setAge(18);
        
        //object 3

        Employee emp3=new Employee();
        emp3.setName("Shree Krishna Budhathoki");
        emp3.setAge(21);
        
        //object 4

        Employee emp4=new Employee();
        emp4.setName("Gaurav Thapa Magar");
        emp4.setAge(25);
        
        //object 5

        Employee emp5=new Employee();
        emp5.setName("Pankaj Subedi");
        emp5.setAge(22);

        Employee youngest=emp1; //Assume emp1 is youngest
        
        Employee[] employees = {emp1, emp2, emp3, emp4, emp5};//All object in the Array for verification

        for (Employee emp:employees) 

 /*Why Use a For-Each Loop?
Simpler Syntax: No need to manage array indices (like for (int i = 0; i < employees.length; i++)).

Less Error-Prone: Automatically handles the iteration logic.

Readability: Clearly expresses "do this for each employee in the list."

*/

        //Employee emp : This declares a temporary variable emp of type Employee. && employees: This is the array we want to loop through.

        if (emp.getAge() < youngest.getAge()) {
                youngest = emp;
            }
            System.out.println("Youngest Employee: " + youngest.getName()+"\n");
//All Employees
             System.out.println("=== All Employees ===\n");
        for (Employee emp : employees) {
            emp.display();  // Calls the display() method for each employee
        }

        }


/* emp.getAge(): Gets the age of the current employee in the loop.

youngest.getAge(): Gets the age of the currently assumed youngest employee.

Comparison:

If the current employee's age is less than the youngest known so far, we update youngest to point to this employee.*/


        // Display youngest employee's name
    


        /*Initial State:
youngest = emp1 (age 25).

Loop Execution:
First iteration (emp = emp1):

Check: 25 < 25? → No → youngest stays emp1.

Second iteration (emp = emp2):

Check: 30 < 25? → No → youngest stays emp1.

Third iteration (emp = emp3):

Check: 22 < 25? → Yes → youngest updates to emp3.

Fourth iteration (emp = emp4):

Check: 28 < 22? → No → youngest stays emp3.

Fifth iteration (emp = emp5):

Check: 20 < 22? → Yes → youngest updates to emp5.

Final Result:
youngest points to emp5 (age 20).*/


    }


