// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

public record Square(double side) implements Shape {
    @Override
    public double area() {
        return side * side;
    }
}