package bank.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FeesCalculatorTransferTest {

    FeesCalculator fc = new FeesCalculator();

    // Student paths

    @Test
    void testPath1() {
        double amount = 150, from = 1700, to = 500;
        boolean student = true;
        double expectedFeeRate = 0.001; // 0.1%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath2() {
        double amount = 150, from = 1700, to = 1500;
        boolean student = true;
        double expectedFeeRate = 0.0005; // 0.05%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath3() {
        double amount = 150, from = 3000, to = 500;
        boolean student = true;
        double expectedFeeRate = 0.0005; // 0.05%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath4() {
        double amount = 150, from = 3000, to = 1500;
        boolean student = true;
        double expectedFeeRate = 0.00025; // 0.025%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath5() {
        double amount = 300, from = 1500, to = 500;
        boolean student = true;
        double expectedFeeRate = 0.0005; // 0.05%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath6() {
        double amount = 300, from = 1500, to = 1500;
        boolean student = true;
        double expectedFeeRate = 0.00025; // 0.025%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath7() {
        double amount = 300, from = 3000, to = 500;
        boolean student = true;
        double expectedFeeRate = 0.0025; // 0.25%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath8() {
        double amount = 300, from = 3000, to = 1500;
        boolean student = true;
        double expectedFeeRate = 0.00125; // 0.125%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    // Non-student paths

    @Test
    void testPath9() {
        double amount = 50, from = 1000, to = 1000;
        boolean student = false;
        double expectedFeeRate = 0.002; // 0.2%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath10() {
        double amount = 50, from = 1000, to = 2500;
        boolean student = false;
        double expectedFeeRate = 0.001; // 0.1%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath11() {
        double amount = 50, from = 5000, to = 1000;
        boolean student = false;
        double expectedFeeRate = 0.01; // 1.0%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath12() {
        double amount = 50, from = 5000, to = 2500;
        boolean student = false;
        double expectedFeeRate = 0.005; // 0.5%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath13() {
        double amount = 300, from = 1000, to = 500;
        boolean student = false;
        double expectedFeeRate = 0.002; // 0.2%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath14() {
        double amount = 300, from = 1000, to = 1500;
        boolean student = false;
        double expectedFeeRate = 0.001; // 0.1%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath15() {
        double amount = 300, from = 3000, to = 500;
        boolean student = false;
        double expectedFeeRate = 0.005; // 0.5%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }

    @Test
    void testPath16() {
        double amount = 300, from = 3000, to = 1500;
        boolean student = false;
        double expectedFeeRate = 0.0025; // 0.25%
        double expected = amount * expectedFeeRate;
        double actual = fc.calculateTransferFee(amount, from, to, student);
        assertEquals(expected, actual, 1e-6);
    }
}
