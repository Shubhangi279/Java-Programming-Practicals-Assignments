package Geometry;

public class Rectangle extends Shape{

    private double length;
    private double breadth;

    public Rectangle(double length, double breadth){
        this.length = length;
        this.breadth = breadth;

    }
    public double getLength(){
        return length;

    }
    public void setLength(double length){
        this.length = length;

    }
    public double getBreadth(){
        return breadth;

    }
    public void setBreadth(double breadth){
        this.breadth = breadth;

    }
    @Override
    public double Area(){
        return length * breadth;
        
    }
}