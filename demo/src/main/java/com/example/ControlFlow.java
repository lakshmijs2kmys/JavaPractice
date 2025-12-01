package com.example;

public class ControlFlow {
    public static void main(String[] args) {
        int number = -5;
        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
        
        String day = "Monday";
        switch (day) {
            case "Monday": System.out.println("Start of the Week"); break;
            case "Friday": System.out.println("End of the Week"); break;
            default: System.out.println("Mid Week");
        }
    }
}
