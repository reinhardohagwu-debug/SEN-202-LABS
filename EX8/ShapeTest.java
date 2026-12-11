// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

public final class ShapeTest {
    private ShapeTest() {
    }

    public static void main(String[] args) {
        checkClose(Math.PI * 4.0, new Circle(2.0).area(), "circle");
        checkClose(9.0, new Square(3.0).area(), "square");
        checkClose(10.0, new Triangle(4.0, 5.0).area(), "triangle");
        checkClose(24.0, new Rectangle(4.0, 6.0).area(), "rectangle");
        System.out.println("All Shape tests passed.");
    }

    private static void checkClose(double expected, double actual, String description) {
        if (Math.abs(expected - actual) > 1.0e-9) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
        }
    }
}