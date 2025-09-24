package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        /**
         * their name
         * - their hours worked (a floating point number)
         * - their pay rate (a floating point number) Calculate their gross pay.
         * Display the employee's name and their gross pay.
          */
        Scanner name = new Scanner(System.in);
        System.out.print("Enter your last name: ");
        String lastName = name.nextLine();

        System.out.print("How many hours did you worked? ");
        float hoursWorked  = name.nextFloat();

        System.out.print("Your pay rate is: ");
        float salary = name.nextFloat();

        System.out.printf("%.0f",hoursWorked * salary);




    }
}
