/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;

/**
 *
 * @author lina
 */

import java.util.ArrayList;
abstract class shape{
    public abstract void draw();
}

class Rectangle extends shape{
    public void draw(){
       System.out.println("circle Rectaangle");
    }
}

class Circle extends shape{
    public void draw(){
        System.out.println("circle class");
    }
}
class test {
    
    public void Draws(ArrayList<? extends shape> lists){
        for(shape s:lists){
            s.draw();
        }
        
        
    
    }

}
public class Mavenproject2 {

    public static void main(String[] args) {
        
        ArrayList<Rectangle> rect = new ArrayList<Rectangle>();
        ArrayList<shape> sh = new ArrayList<shape>();
        
        rect.add(new Rectangle());
        rect.add(new Rectangle());
        
        
        sh.add(new Rectangle());
        sh.add(new Circle());
        
        test obj = new test();
        
        obj.Draws(rect);
        obj.Draws(sh);
        
        System.out.println("Hello World!");
    }
}
