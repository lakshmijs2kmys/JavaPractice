package com.example;

import java.util.Scanner;

public class StringOps {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("1st String:");
        String str = sc.nextLine();

        System.out.println("str length ="+str.length());
        System.out.println("str concatenate ="+str.concat("will"));
        System.out.println("str compare ="+ str.equals("ALWAYS"));
        System.out.println("str compare ignore case ="+str.equalsIgnoreCase("Always"));
        System.out.println("str lowerCase ="+str.toLowerCase());
        System.out.println("str uppercase ="+str.toUpperCase());
        System.out.println("str substring ="+str.substring(2));
        System.out.println("str substring with ="+str.substring(2, 4));
        System.out.println("str char at index ="+str.charAt(5));
        System.out.println("str contains ="+str.contains("ways"));
        System.out.println("str index of w ="+str.indexOf("w"));
        System.out.println("str lt index ="+str.lastIndexOf("a"));

        sc.close();

    }
}
