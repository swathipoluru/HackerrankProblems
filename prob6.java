package com.hakerrank;

import java.util.Scanner;

public class prob6 {
	

	    public static void main(String[] args) {
	        Scanner in = new Scanner(System.in);
	        String S = in.next();
	        int start = in.nextInt();
	        int end = in.nextInt();
	          if(S.matches("[a-zA-Z]+")){
	         String str= S.substring(start,end);
	        System.out.println(str);
	       }
	        
	    }
	}

