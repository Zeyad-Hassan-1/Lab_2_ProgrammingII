package com.mycompany.lab2;

import java.util.Scanner;

public class ProblemOne {

    static Scanner sc = new Scanner(System.in);
    private static String line;
    private static String[] nums;


    public static void checkIfEqual() {
        System.out.print("Enter 3 positive integers separated by \',\':");
        line = sc.nextLine();
        nums = line.split("-");
        if (nums[0].equals(nums[1]) && nums[0].equals(nums[2])) {
            System.out.println("all equal");
        } else if (!(nums[0].equals(nums[1]) || nums[0].equals(nums[2]) || nums[1].equals(nums[2]))) {
            System.out.println("all different");
        } else {
            System.out.println("neither");
        }
    }

}
