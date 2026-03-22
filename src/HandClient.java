import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;

public class HandClient {

    public BufferedImage image;
    public List<Point> points = new ArrayList<>();

    public void fetch() {
        try {
            URL url = new URL("http://localhost:5000/frame");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            StringBuilder response = new StringBuilder();

            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            String json = response.toString();

            points.clear();

            String imgData = json.split("\"image\":\"")[1].split("\"")[0];
            byte[] bytes = Base64.getDecoder().decode(imgData);
            image = ImageIO.read(new ByteArrayInputStream(bytes));

            String pts = json.split("\"points\":\\[")[1].split("]")[0];
            if (!pts.trim().isEmpty()) {
                String[] items = pts.split("\\{");

                for (String item : items) {
                    if (item.contains("x")) {
                        String[] parts = item.split(",");
                        int x = Integer.parseInt(parts[0].split(":")[1]);
                        int y = Integer.parseInt(parts[1].split(":")[1].replace("}", ""));
                        points.add(new Point(x, y));
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
