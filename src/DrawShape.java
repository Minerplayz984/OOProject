import javax.swing.*;
import java.awt.*;

public class DrawShape extends JPanel {
    private Drawable[] arr;

    public DrawShape(Drawable[] arr) {
        this.arr = arr;
    }

    private int indx = 0;

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        g.setColor(Color.YELLOW);
        int x = 50;
        int y = 150;
        Drawable d = arr[indx];

        if (d instanceof Circle)
        {
            Circle c = (Circle) d;
            int r = (int) c.getRadius();
            g.drawOval(x, y, r * 2, r * 2);
            y += r * 2 + 30;
        }
        else if (d instanceof Cube)
        {
            Cube c = (Cube) d;
            int s = (int) c.getSide();
            int q = s / 3;
            g.drawRect(x, y, s, s);
            g.drawRect(x + q, y - q, s, s);
            g.drawLine(x, y, x + q, y - q);
            g.drawLine(x + s, y, x + s + q, y - q);
            g.drawLine(x, y + s, x + q, y + s - q);
            g.drawLine(x + s, y + s, x + s + q, y + s - q);
        }


    }
    public void next()
    {
        if(indx<arr.length-1)
        {
            indx++;
            repaint();
        }
    }
    public void previous()
    {
        if(indx>0)
        {
            indx--;
            repaint();
        }
    }


}
