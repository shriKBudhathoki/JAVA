/*Create an abstract class 'Animals' with two abstract methods 'cats' and 'dogs'. Now create
a class 'Cats' with a method 'cats' which prints "Cats meow" and a class 'Dogs' with a
method 'dogs' which prints "Dogs bark", both inheriting the class 'Animals'. Now create
an object for each of the subclasses and call their respective methods.,*/

//Assignment 5 Q.no 2

abstract class Animal{

abstract void cats(); //abastract means blueprit for child it not implemented by obj and not instiance
abstract void dogs();
}

class Cats extends Animal{ 
    @Override //override method 
    void cats(){ //function for cat also we dont want any return so use void on it 
        System.out.println("Cats meow");
    }
@Override
    void dogs(){
        //Empty because it is cat property not a dog so it is empty

    }
}

class Dogs extends Animal{
    @Override
    void dogs(){
        System.out.println("Dogs barks");
    }
@Override
    void cats(){
        //Empty
    }
}

public class inheart{
    public static void main(String []args)
    {
        Cats myobj=new Cats(); //calling cats property 
        myobj.cats();

        Dogs myob=new Dogs(); //calling dog property
        myob.dogs();
    }
}