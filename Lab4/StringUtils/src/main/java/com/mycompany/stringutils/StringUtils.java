/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.stringutils;

/**
 *
 * @author hassan
 */

interface Checker{
    boolean isBetter(String s1, String  s2);
}


public class StringUtils {
        static String betterString (String s1, String s2, Checker checker){
            if(checker.isBetter(s1, s2)){
                return s1;
            }
            return s2;
        }
        
        public static void main(String[] args) {
        String longer = betterString("Hassan", "Mohamed", (s1, s2) -> s1.length() > s2.length());
        String first = betterString("Hassan", "Mohamed", (s1, s2) -> true);

        System.out.println(longer);  
        System.out.println(first);   
    }
}