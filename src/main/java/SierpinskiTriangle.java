// Written By Quinn Murphy
import javax.swing.*;
import java.awt.*;

// set up the window and display the fractal
public class SierpinskiTriangle extends JFrame {

    public SierpinskiTriangle() {
        setTitle("Sierpinski's Triangle Fractal");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // canvas where the fractal will be drawn
        TriangleCanvas canvas = new TriangleCanvas();
        add(canvas);

        setVisible(true);
    }

    public static void main(String[] args) {
        new SierpinskiTriangle();
    }
}

// class that handles the drawing of the fractal
class TriangleCanvas extends Canvas {

    public void paint(Graphics g) {
        // the three vertices of the initial large triangle
        int x1 = getWidth() / 2;
        int y1 = 50;
        int x2 = 50;
        int y2 = getHeight() - 50;
        int x3 = getWidth() - 50;
        int y3 = getHeight() - 50;

        // Set color
        g.setColor(Color.BLUE);

        // Draw the initial triangle
        int[] xPoints = {x1, x2, x3};
        int[] yPoints = {y1, y2, y3};
        g.fillPolygon(xPoints, yPoints, 3);

        // Start the recursive drawing
        g.setColor(Color.WHITE);
        drawSierpinski(g, x1, y1, x2, y2, x3, y3);
    }

    // Recursive method to draw Sierpinski's Triangle
    private void drawSierpinski(Graphics g, int x1, int y1, int x2, int y2, int x3, int y3) {
        // Calculates the side length to determine if we should stop recursing
        int sideLength = (int) Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        if (sideLength < 4) {
            return;
        }

        // Calculates the midpoints of each side of the triangle
        int midX1 = (x1 + x2) / 2;
        int midY1 = (y1 + y2) / 2;
        int midX2 = (x2 + x3) / 2;
        int midY2 = (y2 + y3) / 2;
        int midX3 = (x1 + x3) / 2;
        int midY3 = (y1 + y3) / 2;

        // Draws the upside-down triangle in the center
        int[] xPoints = {midX1, midX2, midX3};
        int[] yPoints = {midY1, midY2, midY3};
        g.fillPolygon(xPoints, yPoints, 3);

        // Recursively draw triangles in the three remaining triangular spaces
        drawSierpinski(g, x1, y1, midX1, midY1, midX3, midY3);  // Top triangle
        drawSierpinski(g, midX1, midY1, x2, y2, midX2, midY2);  // Bottom-left triangle
        drawSierpinski(g, midX3, midY3, midX2, midY2, x3, y3);  // Bottom-right triangle
    }
}