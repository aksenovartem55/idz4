package finder;

import quadratic.QuadraticTrinomial;

public class RootFinder {
    private QuadraticTrinomial trinomial;

    public RootFinder(QuadraticTrinomial trinomial) {
        this.trinomial = trinomial;
    }

    public QuadraticTrinomial getTrinomial() {
        return trinomial;
    }

    public double getLargestRoot() {
        double[] roots = trinomial.solve();
        if (roots.length == 0) {
            throw new IllegalStateException("У уравнения нет корней");
        }
        double max = roots[0];
        for (double root : roots) {
            if (root > max) {
                max = root;
            }
        }
        return max;
    }
}
