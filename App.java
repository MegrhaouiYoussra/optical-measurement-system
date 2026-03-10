public class App {
  public static void main(String[] args) {
    SimplePoint eyeCenter = new SimplePoint(120, 80);
    SimplePoint glassesCenter = new SimplePoint(140, 90);
    SimplePoint glassesBottom = new SimplePoint(140, 130);

    MeasurementCalculator calculator = new MeasurementCalculator();
    Measurement measurement = calculator.calculate(eyeCenter, glassesCenter, glassesBottom);

    System.out.println("Optical measurement result:");
    System.out.println(measurement);
  }
}