package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner number = new Scanner(System.in);
        System.out.print("Enter the first number:" );
        int number1  = number.nextInt();
        number.nextLine();

        System.out.print("Enter the second number:" );
        int number2  = number.nextInt();
        number.nextLine();

        System.out.println("(A)dd" + "(S)ubtract" + "(M)ultiply" + "(D)ivide");
        System.out.print("Please select an option: ");
        String math = number.nextLine();
        System.out.println(number1 * number2);

    }
}



