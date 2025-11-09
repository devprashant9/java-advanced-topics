package classesAndObjects.topLevelClass;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int num = sc.nextInt();
        System.out.println("The Number is: " +num);
    }
}

// in each java program java.lang package is imported by default
// each class by default extends Object class
