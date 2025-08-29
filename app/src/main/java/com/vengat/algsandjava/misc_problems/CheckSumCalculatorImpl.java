package com.vengat.algsandjava.misc_problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class CheckSumCalculatorImpl implements CheckSumCalculator {

    private int[][] arr;

    public CheckSumCalculatorImpl(int[][] arr) {
        this.arr = arr;
    }

    @Override
    public int calculateCheckSum() {
        int checkSum = 0;
        for (int i = 0; i < arr.length; i++) {
            int[] colMembersArray = new int[arr[i].length];
            for (int j = 0; j < arr[i].length; j++) {
                colMembersArray[j] = arr[j][i];
            }
            Arrays.sort(colMembersArray);
            checkSum += colMembersArray[colMembersArray.length - 1] + colMembersArray[0];
        }
        return checkSum;
    }

    @Override
    public int calculateCheckSumFullyExtensible(Function<int[][], Integer> customLogic) {
        return customLogic.apply(arr);
    }

    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        CheckSumCalculatorImpl checkSumCalculatorImpl = new CheckSumCalculatorImpl(arr);
        System.out.println(checkSumCalculatorImpl.calculateCheckSum());

        int customCheckSum = checkSumCalculatorImpl.calculateCheckSumFullyExtensible(new Function<int[][], Integer>() {
            @Override
            public Integer apply(int[][] customArr) {
                int checkSum = 0;
                int maxLength = 0;

                for (int i = 0; i < customArr.length; i++) {
                    if (customArr[i].length > maxLength) {
                        maxLength = customArr[i].length;
                    }
                }
                for (int i = 0; i < maxLength; i++) {
                    List<Integer> colMembersList = new ArrayList<>();
                    for (int j = 0; j < customArr.length; j++) {

                        if (i < customArr[j].length) {
                            colMembersList.add(customArr[j][i]);
                        }
                    }
                    if (!colMembersList.isEmpty()) {

                        int[] colMembersArray = new int[colMembersList.size()];
                        for (int k = 0; k < colMembersList.size(); k++) {
                            colMembersArray[k] = colMembersList.get(k);
                        }
                        Arrays.sort(colMembersArray);
                        checkSum += colMembersArray[colMembersArray.length - 1] + colMembersArray[0];
                    }
                }
                return checkSum;
            }
        });

        System.out.println(customCheckSum);

    }

}
