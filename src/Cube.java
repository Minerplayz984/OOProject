public class Cube extends ThreeDShape
{
    private double side;
    @Override
    public String toString(){return "Cube";}
    @Override
    public String howtoDrwa()
    {
        return "draw a cube with side "+side;
    }
    @Override
    public double getArea() {return 6*Math.pow(side,2);}
    @Override
    public double getPeritmeter()
    {
        return 12*side;
    }
    @Override
    public double getVolume()
    {
        return Math.pow(side,3);
    }
    public double getSide(){return side;}
    public Cube(double s)
    {
       side=s;
    }
    public Cube(String c,double s)
    {
        super(c);
        side =s;
    }
}