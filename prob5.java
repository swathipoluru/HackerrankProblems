package com.hakerrank;

import java.util.Scanner;

public class prob5 {
	 public static void main(String[] args) {
	        Scanner scanner=new Scanner(System.in);
	         int lineNumber = 1;
	        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
	        while (scanner.hasNextLine()) {
	            String line = scanner.nextLine();
	            System.out.println(lineNumber + " " + line);
	            lineNumber++;
	        }
	            
	        }
	        
}
