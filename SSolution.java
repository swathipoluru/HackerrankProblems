package com.hakerrank;


	import java.util.*;
	import java.security.*;

	public class SSolution {
	    public static void main(String[] args) {
	        DoNotTerminate.forbidExit(); // This is used in Hackerrank to prevent System.exit()
	        try {
	            Scanner in = new Scanner(System.in);
	            int n = in.nextInt();
	            in.close();
	            
	            // Convert integer to string
	            String s = Integer.toString(n);
	            
	            // Check if the conversion is correct
	            if (n == Integer.parseInt(s)) {
	                System.out.println("Good job");
	            } else {
	                System.out.println("Wrong answer.");
	            }
	        } catch (Exception e) {
	            System.out.println("Unsuccessful Termination!!");
	        }
	    }
	}

	// The following class prevents using System.exit()
	class DoNotTerminate {
	    public static void forbidExit() {
	        final SecurityManager securityManager = new SecurityManager() {
	            @Override
	            public void checkPermission(Permission permission) {
	                if (permission.getName().contains("exitVM")) {
	                    throw new SecurityException("System.exit is not allowed!");
	                }
	            }
	        };
	        System.setSecurityManager(securityManager);
	    }
	}

