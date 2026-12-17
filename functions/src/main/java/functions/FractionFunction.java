package functions;

public class FractionFunction implements RealFunction {
    private double a;
    private double b;
    private double c;
    private double d;
    private double left;
    private double right;

    public FractionFunction(double a, double b, double c, double d, double left, double right) {
        if (left > right) {
            throw new IllegalArgumentException("Левая граница больше правой");
        }
        if (c == 0 && d == 0) {
            throw new IllegalArgumentException("Знаменатель равен нулю");
        }
        if (c != 0) {
            double zero = -d / c;
            if (zero >= left && zero <= right) {
                throw new IllegalArgumentException("Знаменатель обращается в ноль на отрезке");
            }
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.left = left;
        this.right = right;
    }

    @Override
    public double getValue(double x) {
        if (x < left || x > right) {
            throw new IllegalArgumentException("Аргумент вне отрезка");
        }
        return (a * x + b) / (c * x + d);
    }

    @Override
    public double getLeft() {
        return left;
    }

    @Override
    public double getRight() {
        return right;
    }
}
