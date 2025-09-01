/* * This program defines a class `convert` that allows the user to input two lengths in feet and inches,
 * adds them together, and displays the total length in feet and inches.
 */

//Assignment 4 Q no 3

import java.util.Scanner;

class feet {
    int feet, inches;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter feet: ");
        feet = sc.nextInt();
        System.out.print("Enter inches: ");
        inches = sc.nextInt();
    }

    void add(feet f1, feet f2) {
        feet = f1.feet + f2.feet;
        inches = f1.inches + f2.inches;

        // Fix: convert inches to feet if >= 12
        if (inches >= 12) {
            feet += inches / 12;     // Add extra feet
            inches = inches % 12;    // Keep only remaining inches
        }
    }

    void display() {
        System.out.println("Total = " + feet + " feet " + inches + " inches");
    }

    public static void main(String[] args) {
        feet a = new feet();
        feet b = new feet();
        feet result = new feet();

        System.out.println("Enter first length:");
        a.input();

        System.out.println("Enter second length:");
        b.input();

        result.add(a, b);
        result.display();
    }
}
