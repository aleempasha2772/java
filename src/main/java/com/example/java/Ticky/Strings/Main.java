package com.example.java.Ticky.Strings;

public class Main {
	
	
	public static void main(String[] args) {
		
		/*
		 * 1.12 switch on a null String
		 * Answer : Null Pointer exception 
		 */
		String cmd = "start";
		switch(cmd) {
		case "start"-> System.out.println("go");
		default -> System.out.println("unknown");
		}
		/*
		 * 1.11 Hash collisions in String keys
		 * 
		 */
		String s1 = "Aa";
        String s2 = "BB";
        System.out.println(s1.hashCode()); // 2112
        System.out.println(s2.hashCode()); // 2112
        System.out.println(s1.equals(s2));  // false
        System.out.println(s1.hashCode() == s2.hashCode()); // true
	}

}
