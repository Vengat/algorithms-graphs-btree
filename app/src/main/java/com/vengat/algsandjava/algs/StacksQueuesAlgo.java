package com.vengat.algsandjava.algs;

import java.util.Stack;

public class StacksQueuesAlgo {

    public String valid_parathesis(String str) {
        if (str == null || str.length() == 0)
            return "Invalid";

        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' && !stack.isEmpty() && stack.peek() == '(') {
                stack.pop();
            } else if (c == '}' && !stack.isEmpty() && stack.peek() == '{') {
                stack.pop();
            } else if (c == ']' && !stack.isEmpty() && stack.peek() == '[') {
                stack.pop();
            } else {
                return "Invalid";
            }
        }
        return stack.isEmpty() ? "Valid" : "Invalid";
    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                switch (token) {
                    case "+":
                        stack.push(operand1 + operand2);
                        break;
                    case "-":
                        stack.push(operand1 - operand2);
                        break;
                    case "*":
                        stack.push(operand1 * operand2);
                        break;
                    case "/":
                        stack.push(operand1 / operand2);
                        break;
                }
            } else {
                // Token is a number
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        StacksQueuesAlgo stack = new StacksQueuesAlgo();
        System.out.println(stack.valid_parathesis("(){}[]"));
        System.out.println(stack.valid_parathesis("({[]})"));
        System.out.println(stack.valid_parathesis("({[})"));
    }

}
