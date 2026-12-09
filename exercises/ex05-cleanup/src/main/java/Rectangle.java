/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {

  /**
   * The width of the rectangle.
   */
  private double width;

  /**
   * The height of the rectangle.
   */
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param w the width
   * @param h the height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the width multiplied by the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Multiplies both dimensions by the given factor.
   *
   * @param factor the scale factor
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Checks whether this rectangle has a greater area than another.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle has a greater area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}