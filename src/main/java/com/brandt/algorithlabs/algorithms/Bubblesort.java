package com.brandt.algorithlabs.algorithms;

public class Bubblesort {

    public static void main(String[] args) {
        int[] arr = {1,37, 17,-15, 100, -32};
        bubblesort(arr);
    }

    private static void bubblesort(int[] arr) {
        for(int lastUnsortedIndex = arr.length -1; lastUnsortedIndex > 0; lastUnsortedIndex--) {
            for(int i = 0; i < lastUnsortedIndex; i++) {
                if(arr[i] > arr[i +1]) {
                    swap(arr, i, i+1);
                }

            }

        }

        printArr(arr);

    }

    private static void swap(int[] arr, int elementIndex1, int elementIndex2) {
        if(elementIndex1 == elementIndex2) return;

        int temp = arr[elementIndex2];
        arr[elementIndex2] = arr[elementIndex1];
        arr[elementIndex1] = temp;

    }

    private static void printArr(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);

        }

    }

}
