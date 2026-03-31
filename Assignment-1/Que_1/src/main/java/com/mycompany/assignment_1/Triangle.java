/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.assignment_1;

public class Triangle extends Shape { // Changed to public
    public Triangle(double base, double height) {
        super(base, height); 
    }

    @Override
    public String calculateArea() {
        return "Triangle Area: " + (0.5 * base * height);
    }
}