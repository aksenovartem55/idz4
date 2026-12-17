package functions;

public class IntegralFunctional<T extends RealFunction> implements Functional<T> {
    private static final int STEPS = 10000;

    private double lower;
    private double upper;

    public IntegralFunctional(double lower, double upper) {
        if (lower > upper) {
            throw new IllegalArgumentException("Нижний предел больше верхнего");
        }
        this.lower = lower;
        this.upper = upper;
    }

    @Override
    public double getValue(T function) {
        if (lower < function.getLeft() || upper > function.getRight()) {
            throw new IllegalArgumentException("Отрезок интегрирования не лежит в области определения функции");
        }
        double h = (upper - lower) / STEPS;
        double sum = 0;
        for (int i = 0; i < STEPS; i++) {
            double x = lower + (i + 0.5) * h;
            sum += function.getValue(x);
        }
        return sum * h;
    }
}
