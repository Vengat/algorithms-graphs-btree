package com.vengat.algsandjava.algs;

import java.util.ArrayList;

public class NQueen {

    static ArrayList<ArrayList<String>> find_all_arrangements(Integer n) {
        // Write your code here.
        ArrayList<ArrayList<String>> arrayOfBoards = new ArrayList<>();
        ArrayList<String> board = prepBoard(n);
        allPossibleWays(arrayOfBoards, board, 0, n);
        return arrayOfBoards;
    }

    static ArrayList<String> prepBoard(int n) {

        ArrayList<String> board = new ArrayList<>();

        String row = "";
        for (int k = 0; k < n; k++) {
            row += "-";
        }

        for (int i = 0; i < n; i++) {
            board.add(row);
        }

        return board;
    }

    static boolean isValid(ArrayList<String> board, int row, int col, int n) {
        int prev_row = row - 1;
        while (prev_row >= 0) {
            if (board.get(prev_row).charAt(col) == 'q')
                return false;
            int diff = row - prev_row;
            if (board.get(prev_row).charAt(col - diff) == 'q' || board.get(prev_row).charAt(col + diff) == 'q')
                return false;

            prev_row--;
        }
        return true;
    }

    static void allPossibleWays(ArrayList<ArrayList<String>> arrayOfBoards, ArrayList<String> board, int row, int n) {

        if (row == n) {
            arrayOfBoards.add(new ArrayList<String>(board));
            return;
        } else {
            int col = 0;
            while (col < n) {
                char[] chars = board.get(row).toCharArray();
                chars[col] = 'q';
                board.set(row, new String(chars));
                if (isValid(board, row, col, n)) {
                    allPossibleWays(arrayOfBoards, board, row + 1, n);
                }
                chars[col] = '-';
                board.set(row, new String(chars));
                col++;
            }
        }
    }

}
