/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2.lab2_p2;

import java.util.Scanner;

/**
 *
 * @author zeyad
 */
public class Lab2_p2 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the members of the first set: ");
        String setOneMembers = sc.nextLine();
        CustomSet set1 = new CustomSet(setOneMembers);
        System.out.print("Please enter the members of the second set: ");
        String setTwoMembers = sc.nextLine();
        CustomSet set2 = new CustomSet(setTwoMembers);
        CustomSet unionSet = set1.union(set2);
        System.out.println("The union of the two sets is " + unionSet.getData());
        System.out.print("The prime numbers that are members of the union:");
        boolean first = true;
        for (int num : unionSet.getData()) {
            if (isPrime(num)) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(num);
                first = false;
            }
        }
    }

    private static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
