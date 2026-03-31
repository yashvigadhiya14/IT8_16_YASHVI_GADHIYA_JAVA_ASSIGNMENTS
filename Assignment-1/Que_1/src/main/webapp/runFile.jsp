<%-- 
    Document   : runFile
    Created on : 18-Dec-2025, 11:17:37 am
    Author     : root
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%-- Import ONLY your package to avoid conflicts --%>

<%@page import="com.mycompany.assignment_1.*"%> 

<!DOCTYPE html>
<html>
    <head>
        <title>Shape Assignment</title>
    </head>
    <body>
        <h1>Java Inheritance & Polymorphism Demo</h1>
        <hr>
        <%
            // 1. UPCASTING: Subclass objects assigned to Superclass reference
            Shape s1 = new Rectangle(10, 5);
            Shape s2 = new Triangle(10, 8);

            out.println("<h3>1. Polymorphism (Area Calculation)</h3>");
            // These call the specific subclass implementations
            out.println(s1.calculateArea() + "<br>");
            out.println(s2.calculateArea() + "<br>");

            out.println("<h3>2. Downcasting</h3>");
            if (s1 instanceof Rectangle) {
                // Explicitly casting back to Rectangle to access its specific method
                Rectangle rect = (Rectangle) s1; 
                out.println("Successfully downcasted Shape to Rectangle!<br>");
                out.println("Feature: " + rect.showRectangleFeature()); 
            }
        %>
    </body>
</html>