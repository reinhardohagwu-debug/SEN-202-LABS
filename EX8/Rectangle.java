// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

public record Rectangle(double width, double height) implements Shape {
    @Override
    public double area() {
        return width * height;
    }
}