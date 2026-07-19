class Shape
{
    public void Area()
    {
        System.out.println("Calculating Area...");
    }
}
class Circle extends Shape
{
    int r = 6;
    public void Area()
    {
        double circle_area = 3.14 * r * r;
        System.out.println("Area of circle :" + circle_area);
    }
}
class Rectangle extends Shape
{
    int l = 4;
    int b = 5;
    public void Area()
    {
        double rectangle_area = l * b;
        System.out.println("Area of rectangle :" + rectangle_area);
    }
}
class Triangle extends Shape
{
    int b = 4;
    int h = 5;
    public void Area()
    {
        double triangle_area = (b * h) / 2;
        System.out.println("Area of rectangle :" + triangle_area);
    }
}
public class ShapeDemo{
    public static void main(String args[]){
        Shape[] shapes = {
                new Circle(), new Rectangle(), new Triangle()
        };

        for (Shape s: shapes)
        {
            s.Area();
        }
    }
}