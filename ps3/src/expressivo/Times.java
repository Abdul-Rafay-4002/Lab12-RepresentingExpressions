package expressivo;

import java.util.Objects;

/**
 * Represents the product of two expressions.
 */
public class Times implements Expression {

    private final Expression left;
    private final Expression right;

    // Abstraction Function:
    //   represents the product of left * right
    // Rep Invariant:
    //   left != null, right != null
    // Safety from Rep Exposure:
    //   left and right are private final and immutable Expressions.

    /**
     * Make a Times expression.
     * @param left the left operand
     * @param right the right operand
     */
    public Times(Expression left, Expression right) {
        this.left = left;
        this.right = right;
        checkRep();
    }

    private void checkRep() {
        assert left != null;
        assert right != null;
    }

    @Override
    public String toString() {
        return "(" + left.toString() + " * " + right.toString() + ")";
    }

    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Times)) return false;
        Times that = (Times) thatObject;
        // Structural equality: children must be equal and in the same order
        return this.left.equals(that.left) && this.right.equals(that.right);
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right, "*");
    }
}