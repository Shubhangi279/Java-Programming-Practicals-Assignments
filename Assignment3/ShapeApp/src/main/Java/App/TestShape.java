import Geometry.Circle;
import Geometry.Rectangle;
import Geometry.Square;

public class TestShape{

    public static void main(String[] arg){

        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(10,5);
        Square square = new Square(4);

        System.out.println("Circle Radius = " + circle.getRadius());
        System.out.println("Circle Area =" + circle.Area());

        System.out.println();

        System.out.println("Rectange Length = " + rectangle.getLength());
        System.out.println("Rectangle Breadth = " + rectangle.getBreadth());
        System.out.println("Rectangle Area = " + rectangle.Area());

        System.out.println();

        System.out.println("Square side = " + square.getside());
        System.out.println("Square Area = " + square.Area());
    
    }
}