/**
 * Rectangle class with width and height properties and methods to compare, scale, and return the
 * area.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a new Rectangle object with the specified width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the area of the rectangle, calculated as width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor at which the rectangle is scaled.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares the areas of two Rectangle objects.
   *
   * @param other Rectangle object that is being compared
   * @return true if self is larger, false otherwise.
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
