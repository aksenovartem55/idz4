package functions;

public class SumFunctional<T extends RealFunction> implements Functional<T> {

    @Override
    public double getValue(T function) {
        double left = function.getLeft();
        double right = function.getRight();
        double middle = (left + right) / 2;
        return function.getValue(left) + function.getValue(middle) + function.getValue(right);
    }
}
