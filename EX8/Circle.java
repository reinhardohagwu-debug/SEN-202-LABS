// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

public record Circle(double radius) implements Shape {
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}