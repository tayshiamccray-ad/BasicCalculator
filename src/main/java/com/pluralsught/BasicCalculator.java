package com.pluralsught;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int firstNumber = keyboard.nextInt();
        keyboard.nextLine(); // consuming CRLF

        System.out.print("Enter the second number: ");
        int secondNumber = keyboard.nextInt();
        keyboard.nextLine(); //consuming CRLF

        System.out.println("Possibile Calculations: /n(A)dd /n(S)ubtraction /n(M)ultiply /n(D)ivide");
        System.out.println("Enter an option: ");
        String Option = keyboard.nextLine();

        System.out.println(firstNumber + " * " + secondNumber + " = " + (firstNumber * secondNumber));
        System.out.printf("%d * %d = %d" , firstNumber, secondNumber,(firstNumber * secondNumber));

    }

}
