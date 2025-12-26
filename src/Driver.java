import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.util.List;
import java.awt.event.*;

public class Driver
{
    public static void main(String[] args) throws IOException
    {
        List<String> lines = List.of();
        try
        {
             lines = Files.readAllLines((Path.of("C:\\fit games\\RDR2_--_fitgirl-repacks.site\\fg-optional-devtools\\OOProject\\src\\input.txt")));
        }
        catch(IOException e)
        {
            System.out.println("Unknown IO error occurred");
            return;
        }
        if(lines.isEmpty())
        {
            System.out.println("File is empty , nothing to compute :( ");
            return;
        }
        int n=0;
        try
        {
             n = Integer.parseInt(lines.get(0).trim());
        }
        catch (NumberFormatException e)
        {
            System.out.println("First line must be a valid integer number of shapes");
            return;
        }
        if(n!=lines.size()-1)
        {
            System.out.println("mismatch between number of shapes and the actual amount inputted!!");
            return;
        }
        if(n<2)
        {
            System.out.println("Minimum amount of shapes must be equal or greater than two!!");
            return;
        }
        Drawable[] arr = new Drawable[n];
        try
        {
        for (int i = 1; i < lines.size(); i++)
        {
            String[] parts = lines.get(i).trim().split("\\s+");
            if(parts.length != 2)
            {
                System.out.println("Each shape line must contain exactly two fields!!");
                return;
            }
            if(parts[0].equalsIgnoreCase("circle"))
            {
                if((Double.parseDouble(parts[1])) >=10 && (Double.parseDouble(parts[1]))  <=300)
                {
                    Circle objC = new Circle(Double.parseDouble(parts[1]));
                    arr[i - 1] = objC;
                }
                else
                {
                    System.out.println("An inputted shape is either too big or too small to display correctly");
                    return ;
                }
            } else if(parts[0].equalsIgnoreCase("cube"))
            {
                if((Double.parseDouble(parts[1])) >=10 && (Double.parseDouble(parts[1]))  <=300)
                {
                    Cube objCube = new Cube(Double.parseDouble(parts[1]));
                    arr[i - 1] = objCube;
                }
                else
                {
                    System.out.println("An inputted shape is either too big or too small to display correctly");
                    return ;
                }
            }
            else
            {
                System.out.println("an inputted shape name is invalid");
                return;
            }
        }
        }
        catch(NumberFormatException e)
        {
            System.out.println("you inputted a wrong format in the area field of a shape");
            return;
        }
        double sum=0;
        for(int i=0;i<arr.length;i++)
        {
            Shape sh = (Shape)arr[i];
            sum += sh.getArea();
        }
        Files.writeString(Path.of("C:\\fit games\\RDR2_--_fitgirl-repacks.site\\fg-optional-devtools\\OOProject\\sumAreas.txt"),"Sum all areas: "+sum);

























        JFrame frama = new JFrame("Shapes from input.txt");
        frama.setSize(1000, 820);
        frama.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frama.setLayout(new BorderLayout());
        DrawShape panel = new DrawShape(arr);
        JButton nextBtn = new JButton("Next");
        JButton prevBtn = new JButton("Previous");

        nextBtn.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {panel.next();}
        });
        prevBtn.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {panel.previous();}
        });
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(prevBtn, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(nextBtn, BorderLayout.CENTER);

        leftPanel.setPreferredSize(new Dimension(85, 0));
        rightPanel.setPreferredSize(new Dimension(60, 0));
        Color bg = Color.decode("#6C3BAA");
        panel.setBackground(bg);
        leftPanel.setBackground(bg);
        rightPanel.setBackground(bg);
        panel.setOpaque(true);
        frama.add(leftPanel, BorderLayout.WEST);
        frama.add(rightPanel, BorderLayout.EAST);
        frama.add(panel, BorderLayout.CENTER);
        frama.setVisible(true);
    }
}