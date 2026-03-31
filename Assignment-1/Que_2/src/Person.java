/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author root
 */
public class Person {
    public String name;
    public String homeAddress, homePhone;
    public String businessAddress, businessPhone;
    public String fax, cell, pager;

    public Person(String name) { this.name = name; }
    
    @Override
    public String toString() { return name; } // Helps display in the list
}