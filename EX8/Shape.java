// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

public sealed interface Shape permits Circle, Square, Triangle, Rectangle {
    double area();
}