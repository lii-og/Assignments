package assignment_1;

import java.util.Arrays;

public class OddQuestions {

    // Question 1: Write a program to clone an array
    public static int[] cloneArray(int[] original) {
        return original.clone();
    }

    // Question 3: Write a program in Java to remove a specific element from an array
    public static int[] removeSpecificElement(int[] arr, int target) {
        int count = 0;
        for (int value : arr) {
            if (value == target) {
                count++;
            }
        }

        if (count == 0) {
            return arr.clone();
        }

        int[] result = new int[arr.length - count];
        int index = 0;
        for (int value : arr) {
            if (value != target) {
                result[index++] = value;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        // Test Question 1
        int[] cloned = cloneArray(numbers);
        System.out.println("Q1 - Cloned array: " + Arrays.toString(cloned));

        // Test Question 3
        int[] afterRemove = removeSpecificElement(numbers, 30);
        System.out.println("Q3 - After removing 30: " + Arrays.toString(afterRemove));
    }
}