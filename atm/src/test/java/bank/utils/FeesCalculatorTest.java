package bank.utils;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Calendar;


// Use of Parameterized helps in this case, since multiple runs of same test are required
public class FeesCalculatorTest {
	FeesCalculator calculator = new FeesCalculator();
	public static final double NOM_AMOUNT = 100.00;
	public static final double NOM_BALANCE = 1000.00;
	public static final int NOM_DAY = Calendar.MONDAY;
    
    @Test
    public void testWithdrawal1_StudentSaturday() {
        // W1: Student + Saturday
    	double exp_fee = NOM_AMOUNT * 0.001;
        double fee = calculator.calculateWithdrawalFee(NOM_AMOUNT, NOM_BALANCE, true, Calendar.SATURDAY);
        
        assertEquals(exp_fee, fee, "Expected: " + exp_fee + " | Received: "+fee);
    }
    
    @Test
    public void testWithdrawal2_StudentSunday() {
        // W2: Student + Sunday
    	double exp_fee = NOM_AMOUNT * 0.001;
        double fee = calculator.calculateWithdrawalFee(NOM_AMOUNT, NOM_BALANCE, true, Calendar.SUNDAY);
        
        assertEquals(exp_fee, fee, "Expected: " + exp_fee + " | Received: "+fee);
    }
    
    @Test
    public void testWithdrawal3_StudentWeekday() {
        // W3: Student + Weekday
    	double exp_fee = 0;
        double fee = calculator.calculateWithdrawalFee(NOM_AMOUNT, NOM_BALANCE, true, Calendar.MONDAY);
        
        assertEquals(exp_fee, fee, "Expected: " + exp_fee + " | Received: "+fee);
    }
    
    @Test
    public void testWithdrawal4_NonStudentLowBalance() {
        // W4: Non-student + balance < $1,000
    	double balance = 200.00;
    	double exp_fee = NOM_AMOUNT * 0.003;
        double fee = calculator.calculateWithdrawalFee(NOM_AMOUNT, balance, false, NOM_DAY);
        
        assertEquals(exp_fee, fee, "Expected: " + exp_fee + " | Received: "+fee);
    }
    
    @Test
    public void testWithdrawal5_NonStudentMediumBalance() {
        // W5: Non-student + $1,000 ≤ balance < $5,000
    	double balance = 2000.00;
    	double exp_fee = NOM_AMOUNT * 0.001;
        double fee = calculator.calculateWithdrawalFee(NOM_AMOUNT, balance, false, NOM_DAY);
        
        assertEquals(exp_fee, fee, "Expected: " + exp_fee + " | Received: "+fee);
    }
    
    @Test
    public void testWithdrawal6_NonStudentHighBalance() {
        // W6: Non-student + balance ≥ $5,000
    	double balance = 6_000.00;
    	double exp_fee = 0;
        double fee = calculator.calculateWithdrawalFee(NOM_AMOUNT, balance, false, NOM_DAY);
        
        assertEquals(exp_fee, fee, "Expected: " + exp_fee + " | Received: "+fee);
    }
    
    @Test
    public void testWithdrawal7_NonStudentVeryHighBalance() {
        // W6: Non-student + balance ≥ $5,000 (but very high)
    	double balance = 15_000.00;
    	double exp_fee = 0;
        double fee = calculator.calculateWithdrawalFee(NOM_AMOUNT, balance, false, NOM_DAY);
        
        assertEquals(exp_fee, fee, "Expected: " + exp_fee + " | Received: "+fee);
    }

}
