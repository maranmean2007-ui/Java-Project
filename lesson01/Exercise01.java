package lesson01;
import java.util.Scanner;


public class Exercise01 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        exercise1();
        
    }
    
    public static void exercise1(){

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();
         // Consume the newline character
        System.out.print("Enter your major: ");
        String major = sc.nextLine();

        System.out.print("Enter your goal: ");
        String goal = sc.nextLine();

        System.out.println("<======================MY PROFILE======================>");
        System.out.println("Name:   " + name);
        System.out.println("Age:    " + age);
        System.out.println("Major:  " + major);
        System.out.println("Goal:   " + goal);
        System.out.println("<=======================================================>");
    }
}

    
