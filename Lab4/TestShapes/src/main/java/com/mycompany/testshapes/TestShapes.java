/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testshapes;
/**
 *
 * @author hassan
 */

import java.util.ArrayList;

abstract class Shape{
    abstract void draw();
        
}

class Rectangle extends Shape {
    @Override
    void draw(){
        System.out.println("Hello from Rectangle.");
    }
}

class Circle extends Shape {
    @Override
    void draw(){
        System.out.println("Hello from Circle.");
    }
}

public class TestShapes {
    static void drawAll(ArrayList<? extends Shape > myList ){
    
        for(Shape s:myList){
            s.draw();
        }
    }
    public static void main(String[] args) {
        ArrayList<Rectangle> rectangles = new ArrayList<>();
        ArrayList<Shape> shapes = new ArrayList<>();
        
        rectangles.add(new Rectangle());
        rectangles.add(new Rectangle());
        
        shapes.add(new Rectangle());
        shapes.add(new Circle());
        
        
        drawAll(rectangles);
        drawAll(shapes);
        
    }
}