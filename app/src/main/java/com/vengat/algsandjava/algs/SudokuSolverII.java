package com.vengat.algsandjava.algs;

import java.util.ArrayList; // Add missing import statement

public class SudokuSolverII {

    static ArrayList<ArrayList<Integer>> solve_sudoku_puzzle(ArrayList<ArrayList<Integer>> board) {
        // Write your code here.
        solve(board, 0, 0);
        return board;
    }
    
    static boolean solve(ArrayList<ArrayList<Integer>> board, int row, int col) {
        if (row >= 9) {
            return true;
        } else if (col == 9) {
            return solve(board, row + 1, 0);
        } else if (board.get(row).get(col) != 0) {
            return solve(board, row, col + 1);
        } else {
            for (int i = 1; i <= 9; i++) {
                if (isValidGrid(board, row, col, i)) {
                    // board[row][col] = i;
                    board.get(row).set(col, i);
                    if (solve(board, row, col + 1)) {
                        return true;
                    } else {
                        board.get(row).set(col, 0);
                    }
                }
            }
            return false;
        }
    }
    
    static boolean isValidGrid(ArrayList<ArrayList<Integer>> board, int row, int col, int val) {
        
        boolean isRow = isValidRow(board, row, val);
        boolean isCol = isValidCol(board, col, val);
        boolean isSubGrid = isValidSubGrid(board, row, col, val);
        
        return isRow & isCol & isSubGrid;
    }
    
    static boolean isValidRow(ArrayList<ArrayList<Integer>> board, int row, int val) {
        for (int i = 0; i < 9; i++) {
            if(board.get(row).get(i) == val) {
                return false;
            }
         }
        return true;
    }
    
    static boolean isValidCol(ArrayList<ArrayList<Integer>> board, int col, int val) {
        for (int i = 0; i < 9; i++) {
            if (board.get(i).get(col) == val) return false;
        }
        return true;
    }
    
    static boolean isValidSubGrid(ArrayList<ArrayList<Integer>> board, int row, int col, int val) {
        // locate the 3 * 3 subgrid
        int subGridRow = (int) Math.floor(row/3) * 3;
        int subGridCol = (int) Math.floor(col/3) * 3;
        
        for(int i = subGridRow; i < subGridRow + 3; i++) {
            for (int j = subGridCol; j < subGridCol + 3; j++) {
                if (board.get(i).get(j) == val) return false;
            }
        }
        return true;
    }

}

