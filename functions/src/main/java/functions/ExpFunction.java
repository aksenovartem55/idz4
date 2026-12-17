package functions;

public class ExpFunction implements RealFunction {
    private double a;
    private double b;
    private double left;
    private double right;

    public ExpFunction(double a, double b, double left, double right) {
        if (left > right) {
            throw new IllegalArgumentException("Левая граница больше правой");
        }
        this.a = a;
        this.b = b;
        this.left = left;
        this.right = right;
    }

    @Override
    public double getValue(double x) {
        if (x < left || x > right) {
            throw new IllegalArgumentException("Аргумент вне отрезка");
        }
        return a * Math.exp(x) + b;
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
