/*Create a class Dog with properties (name,age,color). Provide a separate functions
setName (String), setAge (int) and setcolor (String) to assign values. Finally create fourth
function printAll() which will display all its properties.*/

//Assignment 4 Q no 1 (DONE................)

class Dog{
    private String name;
    private int age;
    private String color;

    //set name
    public void setName(String name)
    {
        this.name=name;
    }

    //set age
    public void setAge(int age)
    {
        this.age=age;
    }

    //set color

    public void setColor(String color)
    {
        this.color=color;
    }

    //printing function
    public void printing()
    {
        System.out.println("Name of Dog "+name);
        System.out.println("Age of Dog "+age);
        System.out.println("Color of Dog "+color);
        System.out.println("Code Sucessfully run");
    }

    //Main Method 
    public static void main(String []args)
    {
        Dog mydog=new Dog();
        mydog.setName("Seru");
        mydog.setAge(45);
        mydog.setColor("Red");
        mydog.printing();
    }
}

