
package program;

import java.util.Scanner;

public class Calculator {

    public static void cul_operation() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int n = sc.nextInt();

        System.out.println("Enter second number:");
        int m = sc.nextInt();

        System.out.println("Addition = " + (n + m));
        System.out.println("Subtraction = " + (n - m));
        System.out.println("Multiplication = " + (n * m));

        if (m != 0) {
            System.out.println("Division = " + ((double)n / m));
        } else {
            System.out.println("Cannot divide by zero");
        }

        sc.close();
    }

    public static void main(String[] args) {

        cul_operation();

    }
}