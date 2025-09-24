package com.pluralsight;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        /**
         * Enter the first number: 5
         * Enter the second number: 12
         * Possible calculations:
         * (A)dd
         * (S)ubtract
         * (M)ultiply
         * (D)ivide
         * Please select an option: M
         * 5 * 12 = 60
         */
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int firstNum = input.nextInt();
        input.nextLine();

        System.out.print("Enter the second number: ");
        int secondNum = input.nextInt();
        input.nextLine();

        System.out.println("Possible calculations: \n (A)dd \n (S)ubtract \n (M)ultiply \n (D)ivid");
        System.out.print("Please select an option: ");
        String later=input.nextLine();
        System.out.printf("%d * %d = %d", firstNum, secondNum, (firstNum*secondNum));

    }
}
