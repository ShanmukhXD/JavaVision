import javax.swing.*;
import java.awt.*;

public class Main extends JPanel {

    HandClient client = new HandClient();
    Renderer renderer = new Renderer();

    public Main() {
        new Timer(30, e -> repaint()).start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        client.fetch();

        if (client.image != null) {

            int imgW = client.image.getWidth();
            int imgH = client.image.getHeight();

            g.drawImage(client.image, 0, 0, imgW, imgH, null);

            if (client.points.size() == 21) {

                renderer.draw(g, client.points);

                int fingers = FingerCounter.count(client.points);

                g.setFont(new Font("Arial", Font.BOLD, 30));
                g.setColor(Color.RED);
                g.drawString("Fingers: " + fingers, 20, 40);
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("JavaVision");
        Main panel = new Main();
        frame.add(panel);
        frame.setSize(640, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
