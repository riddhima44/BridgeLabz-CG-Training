
public class RectangleOverlap {
    public static void main(String[] args) {
        int x1 = 0, y1 = 0;
        int x2 = 5, y2 = 5;
        int x3 = 3, y3 = 3;
        int x4 = 8, y4 = 8;
        int width = Math.min(x2, x4) - Math.max(x1, x3);

        int height = Math.min(y2, y4) - Math.max(y1, y3);
        if (width > 0 && height > 0) {
            int area = width * height;
            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: " + area + " sq.m.");
        } else {
            System.out.println("Zones Overlap: No");
            System.out.println("Overlap Area: 0 sq.m.");
        }
    }
}
