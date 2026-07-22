package util;

import java.util.Scanner;

public class Validation {

    private final Scanner sc = new Scanner(System.in);

    public int inputInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Values of matrix must be the number");

            }

        }

    }

}