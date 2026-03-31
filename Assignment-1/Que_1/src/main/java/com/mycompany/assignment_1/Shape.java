/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.assignment_1;

public abstract class Shape { // Changed to public
    protected double base;
    protected double height;

    public Shape(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public abstract String calculateArea(); // Now returns String
}