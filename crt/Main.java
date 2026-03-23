package crt;
public class Main {
    public static void main(String[] args) {
        CrtTest crtTest = new CrtTest();
        final int RESOLUTION = Constants.Turret.CANCoderResolution;
        // loop through degrees
        for (int i = -180; i < 180; i++) {
            // calculate the would-be encoder readings in rotations.
            // positive rotations of core mechanism yields positive rotations of encoder reads in this system.
            // readings are bound between [0..1)
            double enc1Reading = ((int) mod(((double) i / 360.0 * Constants.Turret.CANCoderOneRatio * (double) RESOLUTION), RESOLUTION)) / (double) RESOLUTION;
            double enc2Reading = ((int) mod(((double) i / 360.0 * Constants.Turret.CANCoderTwoRatio * (double) RESOLUTION), RESOLUTION)) / (double) RESOLUTION;

            // intended reading behavior
            crtTest.encoderOne = enc1Reading;
            crtTest.encoderTwo = enc2Reading;

            // try playing around here to see how things can go wrong

            // swapped gear ratios
            //crtTest.encoderOne = enc2Reading;
            //crtTest.encoderTwo = enc1Reading;

            // inversed encoders
            //crtTest.encoderOne = (1.0 - enc1Reading);
            //crtTest.encoderTwo = (1.0 - enc2Reading);

            // print out the readings to the terminal
            // there may be small error (~1 deg) due to quantization of your encoders to just 4096 ticks.
            System.out.printf("deg: %f, crt: %f, enc1: %f, enc2: %f\n", (double) i, (crtTest.getRotation() * 360), enc1Reading, enc2Reading);
        }
    }

    // needed to always return a positive value
    private static double mod(double a, double b) {
        return ((a % b) + b) % b;
    }

}
