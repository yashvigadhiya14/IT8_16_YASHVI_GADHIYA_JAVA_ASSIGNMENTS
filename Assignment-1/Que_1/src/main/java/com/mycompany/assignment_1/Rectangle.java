/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.assignment_1;

public class Rectangle extends Shape { // Changed to public
    public Rectangle(double base, double height) {
        super(base, height);
    }

    @Override
    public String calculateArea() {
        return "Rectangle Area: " + (base * height);
    }

    public String showRectangleFeature() {
        return "Rectangles have 4 right angles.";
    }
}