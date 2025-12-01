package expressivo;

import java.util.Objects;

/**
 * Represents a variable in the expression.
 */
public class Variable implements Expression {

    private final String name;

    // Abstraction Function:
    //   represents the variable with the case-sensitive identifier 'name'
    // Rep Invariant:
    //   name is not null, not empty, and contains only letters.
    // Safety from Rep Exposure:
    //   name is private final and String is immutable.

    /**
     * Make a Variable.
     * @param name variable name
     */
    public Variable(String name) {
        this.name = name;
        checkRep();
    }

    private void checkRep() {
        assert name != null;
        assert !name.isEmpty();
        assert name.matches("[a-zA-Z]+");
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Variable)) return false;
        Variable that = (Variable) thatObject;
        return this.name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}