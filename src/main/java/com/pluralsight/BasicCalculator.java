package com.pluralsight;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Enter first number: ");
        double num1 = myScanner.nextDouble();

        System.out.println("Enter second number: ");
        double num2 = myScanner.nextDouble();

        System.out.println("Possible Calculations: \n (A)Addition  \n (S)Subtraction \n (M)Multiplication \n (D)Division");
        System.out.println("Please select an option");
        String userInput = myScanner.nextLine();
        myScanner.nextLine();

        System.out.println("Your answer is "+ (num1 * num2));
    }









}
