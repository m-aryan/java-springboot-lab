package com.practice.lab.modules.corejava.arrays;

public class Arrays {
    static void main() {
        System.out.println("\n\n------------------- Array Populated After Declaration -------------------");
        int[] arr = new int[5];        // i.e. [0,0,0,0,0]

        // Populate Array with 22, 45, 43, 56, 23 @index 0, 1, 2, 3, 4
        arr[0] = 22;
        arr[1] = 45;
        arr[2] = 43;
        arr[3] = 56;
        arr[4] = 23;

        // Print arr using foreach loop
        System.out.println("--------------------- Foreach Loop ---------------------");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        // Print arr using regular for loop
        System.out.println("\n------------------- Regular For Loop -------------------");
        for (int i = 0; i <= arr.length - 1; i++) {
            System.out.print(arr[i] + " ");
        }


        // Populating Array during declaration
        System.out.println("\n\n------------------- Array Populated While Declaration -------------------");
        int[] directDeclareArray = {44, 23, 12, 45, 76, 41};

        // Print directDeclareArray using foreach loop
        System.out.println("--------------------- Foreach Loop ---------------------");
        for (int i : directDeclareArray) {
            System.out.print(i + " ");
        }

        // Print directDeclareArray using regular for loop
        System.out.println("\n------------------- Regular For Loop -------------------");
        for (int i = 0; i <= directDeclareArray.length - 1; i++) {
            System.out.print(directDeclareArray[i] + " ");
        }
    }
}
