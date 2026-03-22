import java.awt.*;
import java.util.List;

public class Renderer {

    int[][] connections = {
            {0,1},{1,2},{2,3},{3,4},
            {0,5},{5,6},{6,7},{7,8},
            {0,9},{9,10},{10,11},{11,12},
            {0,13},{13,14},{14,15},{15,16},
            {0,17},{17,18},{18,19},{19,20}
    };

    public void draw(Graphics g, List<Point> points) {

        Graphics2D g2 = (Graphics2D) g;

        g2.setStroke(new BasicStroke(3));
        g2.setColor(Color.GREEN);

        for (int[] c : connections) {
            Point p1 = points.get(c[0]);
            Point p2 = points.get(c[1]);
            g2.drawLine(p1.x, p1.y, p2.x, p2.y);
        }

        g2.setColor(Color.RED);

        for (Point p : points) {
            g2.fillOval(p.x - 4, p.y - 4, 8, 8);
        }
    }
}
