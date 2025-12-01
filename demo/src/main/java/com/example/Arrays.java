package com.example;

public class Arrays {
    public static void main(String[] args) {
        int[] arr = {11, 22, 33, 44, 55, 66, 77, 88, 99};
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        
        int[][] matrix = {{11, 22}, {33, 44}, {55, 66}};
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}

