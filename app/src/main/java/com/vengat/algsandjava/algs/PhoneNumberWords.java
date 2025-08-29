package com.vengat.algsandjava.algs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class PhoneNumberWords {
    
   
    static ArrayList<String> get_words_from_phone_number(String phone_number) {
        // Write your code here.
        ArrayList<String> res = new ArrayList<>();
        HashMap<Character, String> phoneMap = new HashMap<>();
        phoneMap.put('0', "");
        phoneMap.put('1', "");
        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");
        get_words(phone_number, 0, new StringBuilder(), phoneMap, res);
        return res;
    }
    
    static void get_words(String phone_number, int index, StringBuilder current, HashMap<Character, String> phoneMap, ArrayList<String> res) {
        if (index == phone_number.length()) {
            res.add(current.toString());
            return;
        } else {
            String letters = phoneMap.get(phone_number.charAt(index));
            if (letters.isEmpty()) {
                get_words(phone_number, index + 1, current, phoneMap, res);
            } else {
                    for (int i = 0; i < letters.length(); i++) {
                    current.append(letters.charAt(i));
                    get_words(phone_number, index + 1, current, phoneMap, res);
                    current.deleteCharAt(current.length() - 1);
            }
        }
    }
    }
}
