

public class Cat{


    String Cataddress;
    int tails;

    public void dname(String name)
    {
        System.out.println("Cat Name is "+name);
    }

    public void dage(int age)
    {
        System.out.println("Cat Age is "+ age);
    }
    public void setTail(int tail)
    {
            tails = tail;
    }

    public void setAddress(String add)
    {
        Cataddress = add;
    }

    public int getTail()
    {
        System.out.println("Cat has"+tails);
        return tails;
    }

    public String getAddress()
    {
        System.out.println("Cat address "+Cataddress);
        return Cataddress;
    }

    public static void main (String []arg){

    Cat p1 = new Cat();
    p1.dname("Kitty");
    p1.setTail(1);
    p1.setAddress("Newroad");

    p1.getTail();
    p1.getAddress();
    }
}