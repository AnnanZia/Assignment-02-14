package edu.txst.assignment2;

public class Square implements Shape{
    private double side;

    Square(double s) {
        side = s;
    }
    
    public String getClassName() {
        return "Square";
    }
    
    public double getArea() {
        return side * side;
    }
    
    public String toString() {
        return "Square (s=" + side + ")";
    }
}
