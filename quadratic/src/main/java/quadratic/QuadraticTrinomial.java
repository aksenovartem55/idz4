package quadratic;

public class QuadraticTrinomial {
    private double a;
    private double b;
    private double c;

    public QuadraticTrinomial(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("Коэффициент a не может быть равен нулю");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    public double[] solve() {
        double d = b * b - 4 * a * c;
        if (d < 0) {
            return new double[0];
        }
        if (d == 0) {
            return new double[]{-b / (2 * a)};
        }
        double sqrtD = Math.sqrt(d);
        double x1 = (-b - sqrtD) / (2 * a);
        double x2 = (-b + sqrtD) / (2 * a);
        return new double[]{Math.min(x1, x2), Math.max(x1, x2)};
    }

    @Override
    public String toString() {
        return "QuadraticTrinomial{a=" + a + ", b=" + b + ", c=" + c + "}";
    }
}
