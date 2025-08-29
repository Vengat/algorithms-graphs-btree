package com.vengat.algsandjava.algs;

public class AlgTest {

    public void printTwoDimArray(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(" arr[" + i + "][" + j + "]----->" + arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        AlgTest algTest = new AlgTest();
        int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        algTest.printTwoDimArray(arr);

        int[][] arr2 = { { 1, 2 }, { 3, 4 }, { 5, 6 } };
        algTest.printTwoDimArray(arr2);
    }

}
