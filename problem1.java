package com.hakerrank;

import java.util.Scanner;

public class problem1 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

        System.out.println("================================");

        for (int i = 0; i < 3; i++) {
            String s1 = scan.next();
            int x = scan.nextInt();

            // %-15s  -> left-justify string in 15 character width
            // %03d   -> 3 digits with leading zeroes
            System.out.printf("%-15s%03d%n", s1, x);
        }

        System.out.println("================================");
    }
}

	


