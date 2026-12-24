/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject4;

/**
 *
 * @author lina
 */
interface test1{
    boolean isBetter(String s1,String s2);
}
class test2{
    static String betterString(String s1,String s2,test1 t){
       if(t.isBetter(s1, s2)){
           return s1;
       }  return s2;
    }

}


public class Mavenproject4 {
    
    
        static boolean checkString(String str) {

        for (int i = 0; i < str.length(); i++) {

            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {

        String  longer = test2.betterString("lina","hassan",(s1,s2)-> s1.length() > s2.length());
        String  first = test2.betterString("lina","hassan",(s1,s2)-> true);
        
        System.out.println(longer);
        System.out.println(first);

        System.out.println(checkString("linaaaaa"));

        System.out.println("Hello World!");
    }
}
