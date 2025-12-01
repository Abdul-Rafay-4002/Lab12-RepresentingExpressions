package expressivo;

import java.util.Objects;

/**
 * Represents a nonnegative integer or floating-point number in the expression.
 */
public class Number implements Expression {

    private final double value;

    // Abstraction Function:
    //   represents the numeric value 'value'
    // Rep Invariant:
    //   value is finite (not infinite or NaN) and >= 0 (per PS3 specs)
    // Safety from Rep Exposure:
    //   value is a private final primitive double, so it is immutable.

    /**
     * Make a Number.
     * @param value numeric value
     */
    public Number(double value) {
        this.value = value;
        checkRep();
    }

    private void checkRep() {
        assert !Double.isInfinite(value);
        assert !Double.isNaN(value);
        assert value >= 0;
    }

    @Override
    public String toString() {
        // If it looks like an integer, print as integer for cleaner output,
        // otherwise print as double.
        if (value == (long) value) {
            return String.format("%d", (long) value);
        }
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Number)) return false;
        Number that = (Number) thatObject;
        // Compare double values. This handles 1 == 1.0 correctly.
        return Double.compare(this.value, that.value) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}