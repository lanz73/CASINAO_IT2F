
package casinao;

import java.util.Scanner;

public class Activity1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int select;

        System.out.println("----- WELCOME TO MY ACTIVITY PORTFOLIO -----");
        System.out.println("Name: LANZ REINER");
        System.out.println("SECTION: BSIT-F1");
        System.out.println("--------------------------------------------");
        System.out.println("CONTENTS");
        System.out.println("--------------------------------------------");
        System.out.println("1. Activity No. 1");
        System.out.println("Enter Selected Activity: ");

        select = sc.nextInt();

        if (select == 1) {

            Activity1 ac1 = new Activity1();
            ac1.nameGreetings();

        } else {
            System.out.println("Activity Not Found");
        }

        sc.close();
    }

    public void nameGreetings() {

        Scanner sc = new Scanner(System.in);

        String name;
        int byear;

        System.out.println("Enter your name: ");
        name = sc.nextLine();

        System.out.println("Enter your birth year: ");
        byear = sc.nextInt();

        int age = 2026 - byear;

        System.out.println("Greetings " + name);
        System.out.println("Your age is: " + age);
    }
}