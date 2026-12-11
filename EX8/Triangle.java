// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

public record Triangle(double base, double height) implements Shape {
    @Override
    public double area() {
        return base * height / 2.0;
    }
}