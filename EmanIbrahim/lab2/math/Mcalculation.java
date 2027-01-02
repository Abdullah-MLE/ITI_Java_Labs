package math;

public class Mcalculation implements IMcalculation {
    @Override
    public double calculate(double c) {
        return (c * 1.8) + 32;
    }
}
