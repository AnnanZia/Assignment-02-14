package edu.txst.assignment2;

public class Circle implements Shape{
    private double radius;

    Circle(double r) {
        radius = r;
    }

    public String getClassName() {
        return "Circle";
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    public String toString() {
        return "Circle (r=" + radius + ")";
    }
}