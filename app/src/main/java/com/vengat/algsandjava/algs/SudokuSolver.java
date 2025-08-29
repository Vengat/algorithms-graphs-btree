package com.vengat.algsandjava.algs;

import java.util.ArrayList;
class SudokuSolver {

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
                if (solve(board, row, col + 1)) return true;
                // board[row][col] = 0;
                board.get(row).set(col, 0);
            }
        }
        return false;
    }
    
}

static boolean isValidGrid(ArrayList<ArrayList<Integer>> board, int row, int col, int val) {
    // check if the number is not repeated in any of the columns in the row
    boolean isRow = isValidRow(board, row, val);
    boolean isCol = isValidColumn(board, col, val);
    boolean isGrid = isValidSubGrid(board, row, col, val);
    return isRow & isCol & isGrid;
}

static boolean isValidRow(ArrayList<ArrayList<Integer>> board, int row, int val) {
    if (val == 0) return false;
    for(int i = 0; i < 9; i++) {
        if (board.get(row).get(i) == val) {
            return false;
        }
    }
    return true;
}

static boolean isValidColumn(ArrayList<ArrayList<Integer>> board, int col, int val) {
    if (val == 0) return false;
    for(int i = 0; i < 9; i++) {
        if (board.get(i).get(col) == val) {
            return false;
        }
    }
    return true;
}

static boolean isValidSubGrid(ArrayList<ArrayList<Integer>> board, int row, int col, int val) {
    if (val == 0) return false;
    int rowBeginOfSubgrid = (int) Math.floor((row)/3) * 3;
    int colBeginOfSubgrid = (int) Math.floor((col)/3) * 3;
    for (int i = rowBeginOfSubgrid; i < rowBeginOfSubgrid + 3; i++) {
        for (int j = colBeginOfSubgrid; j < colBeginOfSubgrid + 3; j++) {
            if(board.get(i).get(j) == val) {
                return false;
            }
        }
    }
    return true;
}

static boolean isValidSudoku(ArrayList<ArrayList<Integer>> board) {
    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9; j++) {
            if (!isValidGrid(board, i, j, board.get(i).get(j))) {
                return false;
            }
        }
    }
    return true;
}


}