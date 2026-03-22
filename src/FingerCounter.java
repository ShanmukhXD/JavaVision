import java.awt.*;
import java.util.List;

public class FingerCounter {

    public static int count(List<Point> p) {
        int count = 0;

        if (p.get(4).x > p.get(3).x) count++;

        if (p.get(8).y < p.get(6).y) count++;
        if (p.get(12).y < p.get(10).y) count++;
        if (p.get(16).y < p.get(14).y) count++;
        if (p.get(20).y < p.get(18).y) count++;

        return count;
    }
}
