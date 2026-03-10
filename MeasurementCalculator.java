public class MeasurementCalculator {

  public Measurement calculate(SimplePoint eyeCenter,
      SimplePoint glassesCenter,
      SimplePoint glassesBottom) {

    double distancePixels = calculateDistance(eyeCenter, glassesCenter);
    double heightPixels = calculateHeight(eyeCenter, glassesBottom);

    return new Measurement(distancePixels, heightPixels, eyeCenter, glassesCenter, glassesBottom);
  }

  private double calculateDistance(SimplePoint p1, SimplePoint p2) {
    double dx = p1.getX() - p2.getX();
    double dy = p1.getY() - p2.getY();
    return Math.sqrt(dx * dx + dy * dy);
  }

  private double calculateHeight(SimplePoint eyeCenter, SimplePoint glassesBottom) {
    return Math.abs(eyeCenter.getY() - glassesBottom.getY());
  }
}