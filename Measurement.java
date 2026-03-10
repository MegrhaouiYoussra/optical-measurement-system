public class Measurement {
  private double distancePixels;
  private double heightPixels;
  private SimplePoint eyeCenter;
  private SimplePoint glassesCenter;
  private SimplePoint glassesBottom;

  private static final double CONVERSION_FACTOR = 0.5; // mm per pixel

  public Measurement(double distancePixels, double heightPixels,
      SimplePoint eyeCenter, SimplePoint glassesCenter, SimplePoint glassesBottom) {
    this.distancePixels = distancePixels;
    this.heightPixels = heightPixels;
    this.eyeCenter = eyeCenter;
    this.glassesCenter = glassesCenter;
    this.glassesBottom = glassesBottom;
  }

  public double getDistancePixels() {
    return distancePixels;
  }

  public double getHeightPixels() {
    return heightPixels;
  }

  public double getDistanceMm() {
    return distancePixels * CONVERSION_FACTOR;
  }

  public double getHeightMm() {
    return heightPixels * CONVERSION_FACTOR;
  }

  @Override
  public String toString() {
    return "Measurement{" +
        "distancePixels=" + distancePixels +
        ", distanceMm=" + getDistanceMm() +
        ", heightPixels=" + heightPixels +
        ", heightMm=" + getHeightMm() +
        ", eyeCenter=" + eyeCenter +
        ", glassesCenter=" + glassesCenter +
        ", glassesBottom=" + glassesBottom +
        '}';
  }
}