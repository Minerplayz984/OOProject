import java.awt.*;
import java.util.*;
public abstract class Shape implements Drawable
{
    private Date dateCreated;
    private String color;
    public String getColor(){return color;}
    public void setColor(String c){color = c;}
    public Date getDateCreated()
    {
        return dateCreated;
    }
    public abstract double getArea();
    public abstract double getPeritmeter();
    Shape()
    {
        dateCreated = new Date();
    }
    Shape(String c)
    {
        this();
        color = c;
    }
}