package crt;
/**
 * Copypasted from the crt19 branch
 */
public class CrtTest {
  public double encoderOne = 0.0;
  public double encoderTwo = 0.0;


  public double getRotation() {
    // returns rotations relative to locked position

    // Based off of 4522's "brute force" solver:
    // https://www.chiefdelphi.com/uploads/short-url/vvrM1V1pqvDnnZfHtAhS02mBVIi.pdf

    // HACK: Look. I know this value works, okay?
    final int GCD = 90;
    final double LCM = lcm(Constants.Turret.CANCoderOneRatio, Constants.Turret.CANCoderTwoRatio);
    // Range of motion in rotations
    final double ROTATIONAL_RANGE =
        LCM / Constants.Turret.CANCoderOneRatio / Constants.Turret.CANCoderTwoRatio;

    //double encoderOne = inputs.encoderOneRot;
    //double encoderTwo = inputs.encoderTwoRot;

    double bestError = Double.MAX_VALUE;
    double turretFullRotations = 0.5;

    // look for the entry in both lists of possible values that is the same.
    for (int i = 0; i < GCD; i++) {
      // generate the candidate rotation value from encoder 1
      double candidate1 =
          mod((encoderOne + (double) i) / Constants.Turret.CANCoderOneRatio, ROTATIONAL_RANGE);
      for (int j = 0; j < GCD; j++) {
        // generate the candidate rotation value from encoder 2
        double candidate2 =
            mod(((encoderTwo + (double) j) / Constants.Turret.CANCoderTwoRatio), ROTATIONAL_RANGE);
        double error = Math.abs(candidate2 - candidate1);
        if (error < bestError) {
          bestError = error;
          turretFullRotations = candidate1;
        }
      }
    }
    //Logger.recordOutput("Turret/rotationRange", ROTATIONAL_RANGE);
    //Logger.recordOutput("Turret/fullRotations", turretFullRotations);
    return turretFullRotations;
  }

  private static double mod(double a, double b) {
    return ((a % b) + b) % b;
  }

  /**
   * Least common multiple that works on fractional values.
   *
   * @param a value a
   * @param b value b
   * @return least common multiple
   */
  private static double lcm(double a, double b) {
    double i = 1.0;
    while (true) {
      if (a * i % b < 0.001) {
        return a * i;
      }
      i += 1.0;
    }
  }
}
