/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lettercheck;

/**
 *
 * @author hassan
 */
public class LetterCheck {
    static boolean onlyLetters(String str){
        if(str.isEmpty()){return false;}
        for(int i=0; i<str.length(); i++){
            if(!Character.isLetter(str.charAt(i))){ return false;}
            
        
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(""+onlyLetters("Hassan"));
         System.out.println(""+onlyLetters("Hassan2123"));
    }
}
