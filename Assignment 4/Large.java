/*Create a class Largest with the method setdata() and display() with required data to find
largest number among three number inputted by user.*/


//Assignment 4 Q.no 2

import java.util.Scanner;

class Large {
    int no1, no2, no3;
    Scanner a = new Scanner(System.in);

    public void setdata() {
        System.out.print("Enter no 1: ");
        no1 = a.nextInt();

        System.out.print("Enter no 2: ");
        no2 = a.nextInt();

        System.out.print("Enter no 3: ");
        no3 = a.nextInt();
    }

    public void display() {
        int largest;

        if (no1 >= no2 && no1 >= no3) {
            largest = no1;
        } else if (no2 >= no1 && no2 >= no3) {
            largest = no2;
        } else {
            largest = no3;
        }

        System.out.println("The largest number is: " + largest);
    }

    public static void main(String[] args) {
        Large myobj = new Large();
        myobj.setdata();
        myobj.display();
    }
}
// This code defines a class Largest that allows the user to input three numbers and then determines and displays the largest of those numbers.