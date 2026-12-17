package functions;

public interface Functional<T extends RealFunction> {
    double getValue(T function);
}
