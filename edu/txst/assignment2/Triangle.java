package edu.txst.assignment2;

public class Triangle implements Shape{
    private double base;
    private double height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }
    
    public String getClassName() {
        return "Triangle";
    }

    public double getArea() {
        return 0.5 * base * height;
    }
    
    public String toString() {
        return "Triangle (b=" + base + ", h=" + height + ")";
    }
}
