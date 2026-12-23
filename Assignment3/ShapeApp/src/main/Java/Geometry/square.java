package Geometry;

public class Square extends Shape{

    private double side;

    public square(double side){
        this.safe = side;

    }
    public double getSide(){
        return side;

    }
    public void setSide(doible side){
        this.side = side;

    }
    @Override
    public double Area(){
        return side * side;
        
    }
}
