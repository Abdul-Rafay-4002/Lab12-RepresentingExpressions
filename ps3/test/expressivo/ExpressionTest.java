package expressivo;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Tests for the Expression abstract data type.
 */
public class ExpressionTest {

    // Testing strategy
    //   Number:
    //      equals(): test equal values, different values, int vs double representation
    //      toString(): check string output
    //   Variable:
    //      equals(): same name, case sensitivity
    //      toString(): check string output
    //   Plus/Times:
    //      equals(): structural equality, recursive checks, grouping differences (associativity)
    //      toString(): recursive string generation with parens
    //   hashCode():
    //      Consistency with equals()
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    @Test
    public void testNumberEqualityAndHashCode() {
        Expression n1 = new Number(1);
        Expression n2 = new Number(1.0);
        Expression n3 = new Number(2.5);
        
        // Test: Integers that can be represented exactly as a double should be considered equal 
        assertTrue("1 should equal 1.0", n1.equals(n2));
        assertTrue("Hashes should equal", n1.hashCode() == n2.hashCode());
        
        assertFalse("1 should not equal 2.5", n1.equals(n3));
    }

    @Test
    public void testVariableEquality() {
        Expression v1 = new Variable("x");
        Expression v2 = new Variable("x");
        Expression v3 = new Variable("X"); // Case sensitivity
        
        assertTrue("x should equal x", v1.equals(v2));
        assertFalse("x should not equal X", v1.equals(v3));
    }

    @Test
    public void testPlusStructuralEquality() {
        Expression one = new Number(1);
        Expression x = new Variable("x");
        
        Expression e1 = new Plus(one, x); // 1 + x
        Expression e2 = new Plus(one, x); // 1 + x
        Expression e3 = new Plus(x, one); // x + 1
        
        assertTrue("Identical structures should be equal", e1.equals(e2));
        
        // Test: 1 + x is not equal to x + 1 [cite: 45]
        assertFalse("Order matters: 1+x != x+1", e1.equals(e3));
    }

    @Test
    public void testGroupingEquality() {
        // Test: (3 + 4) + 5 vs 3 + (4 + 5)
        // Manual says: equality of different groupings is NOT specified, 
        // but structural equality implies they are strictly different trees. [cite: 42]
        
        Expression n3 = new Number(3);
        Expression n4 = new Number(4);
        Expression n5 = new Number(5);
        
        Expression groupLeft = new Plus(new Plus(n3, n4), n5); // (3+4)+5
        Expression groupRight = new Plus(n3, new Plus(n4, n5)); // 3+(4+5)
        
        assertFalse("Different groupings imply different trees", groupLeft.equals(groupRight));
    }
    
    @Test
    public void testComplexToString() {
        Expression n3 = new Number(3);
        Expression n4 = new Number(4);
        Expression x = new Variable("x");
        
        // (3 + 4) * x
        Expression e = new Times(new Plus(n3, n4), x);
        
        // We expect toString to validly represent the tree with parenthesis
        assertEquals("((3 + 4) * x)", e.toString());
    }
}