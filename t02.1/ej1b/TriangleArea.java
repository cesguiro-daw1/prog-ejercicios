public class TriangleArea {

    static void main() {
        final int BASE = 5;
        final int HEIGHT = 9;

        // Sin el cast, la división es entera (22) y el decimal se pierde antes de guardarlo.
        float area = (float) BASE * HEIGHT / 2;

        IO.println("Área: " + area);
    }
}
