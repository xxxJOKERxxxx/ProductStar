package com.productstar.step1.block2.strings;

public class Task39_ContainsA {
    public static void main(String[] args) {
        String text = "Hello Java";
        boolean result = containsA(text);
        System.out.println(result);

    }

   public static boolean containsA(String text) {
        for (int i = 0; i < text.length(); i++) {
           char c = text.charAt(i);
            if (c == 'a') {
                return true;
            }
        }
        return  false;
    }
}
