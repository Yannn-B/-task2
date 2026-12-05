package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OperatorTest {
    @Test
    void testAdd(){
        Operator op = new Add();
        assertEquals(7,op.calculate(3,4));
    }
    @Test
    void testSub(){
        Operator op = new Sub();
        assertEquals(2,op.calculate(5,3));
    }
    @Test
    void testMul(){
        Operator op = new Mul();
        assertEquals(12,op.calculate(3,4));
    }
    @Test
    void testDivNormal(){
        Operator op = new Div();
        assertEquals(2,op.calculate(6,3));
    }
    @Test
    void testDivZero(){
        Operator op = new Div();
        assertThrows(ArithmeticException.class,()->op.calculate(5,0));
    }
    @Test
    void testDivNotInt(){
        Operator op = new Div();
        assertThrows(ArithmeticException.class,()->op.calculate(5,2));
    }
}
