
//object assignment
class Car{
    String Color;
    String Name;
}

public class poo{
    public static void main(String[]args)
    {
        Car mycar;
        mycar=new Car();
        Car b1=mycar;

        mycar.Color="Red";
        mycar.Name="Bugatti";
        b1.Name="Lambo";
        System.out.println("Car Assignment"+b1.Name);
        System.out.println("Car color"+mycar.Color);
        System.out.println("Car Name"+mycar.Name);
    }
}


   