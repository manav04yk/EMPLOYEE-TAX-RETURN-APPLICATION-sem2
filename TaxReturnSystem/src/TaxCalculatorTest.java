import static org.junit.Assert.*;
import org.junit.Test;

public class TaxCalculatorTest {

    // Test normal case
    @Test
    public void testNormalCase() {
        double result = TaxCalculator.calculateTax(50000, 5000, 5000);
        assertEquals(4000, result, 0.01);
    }

    // Test zero tax case
    @Test
    public void testZeroTax() {
        double result = TaxCalculator.calculateTax(10000, 8000, 5000);
        assertEquals(0, result, 0.01);
    }

    //  Test another case
    @Test
    public void testAnotherCase() {
        double result = TaxCalculator.calculateTax(30000, 10000, 5000);
        assertEquals(1500, result, 0.01);
    }
}