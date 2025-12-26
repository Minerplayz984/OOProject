public class Circle extends Shape
{
    private double radius;

    @Override
    public String howtoDrwa()
    {
        return "draw a circle with radius "+radius;
    }
    @Override
    public String toString()
    {
        return"Circle";
    }
    @Override
    public double getArea()
    {
        return Math.PI * Math.pow(radius,2);
    }
    @Override
    public double getPeritmeter()
    {
        return 2*Math.PI*radius;
    }
    public double getRadius() {return radius;}
 public Circle(double r)
    {
        radius = r;
    }
    public Circle(String c,double r)
    {
        super(c);
        radius = r;
    }
}