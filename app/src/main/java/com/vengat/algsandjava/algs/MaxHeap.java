package com.vengat.algsandjava.algs;

public class MaxHeap {

    public static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, n, largest);
        }
    }

    public static void buildHeap(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    public static void insert(int[] arr, int newNum) {
        int n = arr.length;
        if (n == 0) {
            arr[0] = newNum;
        } else {
            arr[n] = newNum;
            for (int i = n / 2 - 1; i >= 0; i--) {
                heapify(arr, n, i);
            }
        }
    }

    public static void delete(int[] arr, int num) {
        int n = arr.length;
        int i;
        for (i = 0; i < n; i++) {
            if (num == arr[i]) {
                break;
            }
        }

        int temp = arr[i];
        arr[i] = arr[n - 1];
        arr[n - 1] = temp;

        for (int j = n / 2 - 1; j >= 0; j--) {
            heapify(arr, n - 1, j);
        }
    }

    public static void getMax(int[] arr) {
        System.out.println("Max: " + arr[0]);
    }

    public static void popMax(int[] arr) {
        int n = arr.length;
        int temp = arr[0];
        arr[0] = arr[n - 1];
        arr[n - 1] = temp;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n - 1, i);
        }
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;
        buildHeap(arr);
        for (int i = n - 1; i >= 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }
}
