//Create a class named dog with properties name,age and color
// implemented seperate method :setName(String),setAge(int)and setColor (String) to assign values and a method printall()to display all attributes

public class Dog
{
    private int age;
    private String color,name;

    public void setName(String name)
    {
        this.name=name;
    }

    public void setAge(int age)
    {
        this.age=age;
    }

    public void setColor(String color)
    {
        this.color=color;
    }

public String getName()
{
    return name;
}

public int getage()
{
    return age;
}

public String getColor()
{
    return color;
}

public void printall()
{
    System.out.println("Name "+name);
    System.out.println("Age "+age);
    System.out.println("Color "+color);
}



    public static void main(String[]args)
    {
        details obj= new details();
        obj.setName("Candy");
        obj.setAge(19);
        obj.setColor("Brown");
        obj.printall();

    }
}