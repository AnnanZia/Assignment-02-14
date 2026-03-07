package edu.txst.assignment2;

public class Rectangle implements Shape{
    private double width;
    private double height;

    Rectangle(double w, double h) {
        width = w;
        height = h;
    }
    
    public String getClassName() {
        return "Rectangle";
    }
    
    public double getArea() {
        return width * height;
    }
    
    public String toString() {
        return "Rectangle (" + width + "x" + height + ")";
    }
}
