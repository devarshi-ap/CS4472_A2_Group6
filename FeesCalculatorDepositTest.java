package bank.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

// Use of Parameterized helps in this case, since multiple runs of same test are required
class FeesCalculatorDepositTest {
    FeesCalculator calculator = new FeesCalculator();

    @Test
    public void DuP1(){
        // testing
        // is student true
        // amount greater than 50; -> 60
        // balance greater than 500; -> 600
        // interesetPercentage fee should be 0.5%
        double amount = 60;
        double balance = 600;
        boolean student = true;
        double fee = 0.005;
        //calculateDepositInterest returns fee*amount must check for this value in assertEquals
        double interest = fee*amount;
        assertEquals(interest,calculator.calculateDepositInterest(amount,balance,student));
    }

    @Test
    public void DuP2(){
        // testing
        // is student true
        // amount greater than 50; -> 60
        // balance less than or equal to 500; -> 400
        // interesetPercentage fee should be 0.25%
        double amount = 60;
        double balance = 400;
        boolean student = true;
        double fee = 0.0025;
        //calculateDepositInterest returns fee*amount must check for this value in assertEquals
        double interest = fee*amount;
        assertEquals(interest,calculator.calculateDepositInterest(amount,balance,student));
    }

    @Test
    public void DuP3(){
        // testing
        // is student true
        // amount greater less than equal to 50; -> 40
        // balance greater than 5000; -> 6000
        // interesetPercentage fee should be 0.5%
        double amount = 40;
        double balance = 6000;
        boolean student = true;
        double fee = 0.005;
        //calculateDepositInterest returns fee*amount must check for this value in assertEquals
        double interest = fee*amount;
        assertEquals(interest,calculator.calculateDepositInterest(amount,balance,student));
    }

    @Test
    public void DuP4(){
        // testing
        // is student true
        // amount less than equal to 50; -> 40;
        // balance less than equal to 5000 ; -> 4000
        // interesetPercentage fee should be 0%
        double amount = 40;
        double balance = 4000;
        boolean student = true;
        double fee = 0;
        //calculateDepositInterest returns fee*amount must check for this value in assertEquals
        double interest = fee*amount;
        assertEquals(interest,calculator.calculateDepositInterest(amount,balance,student));
    }

    @Test
    public void DuP5(){
        // testing
        // is student false
        // amount greater than 250; -> 300
        // balance greater than 2500; -> 3000
        // interesetPercentage fee should be 0.8%
        double amount = 300;
        double balance = 3000;
        boolean student = false;
        double fee = 0.008;
        //calculateDepositInterest returns fee*amount must check for this value in assertEquals
        double interest = fee*amount;
        assertEquals(interest,calculator.calculateDepositInterest(amount,balance,student));
    }

    @Test
    public void DuP6(){
        // testing
        // is student false
        // amount greater than 250; ->300
        // balance less than equal to 2500; -> 2000
        // interesetPercentage fee should be 0.4%
        double amount = 300;
        double balance = 2500;
        boolean student = false;
        double fee = 0.004;
        //calculateDepositInterest returns fee*amount must check for this value in assertEquals
        double interest = fee*amount;
        assertEquals(interest,calculator.calculateDepositInterest(amount,balance,student));
    }

    @Test
    public void DuP7(){
        // testing
        // is student false
        // amount less than equal to 250; -> 200
        // balance greater than 10 000; -> 11 000
        // interesetPercentage fee should be 0%
        double amount = 200;
        double balance = 11_000;
        boolean student = false;
        double fee = 0;
        //calculateDepositInterest returns fee*amount must check for this value in assertEquals
        double interest = fee*amount;
        assertEquals(interest,calculator.calculateDepositInterest(amount,balance,student));
    }

    @Test
    public void DuP8(){
        // testing
        // is student false
        // amount less than equal to 250; -> 200
        // balance less than equal to 10 000; -> 9000
        // interesetPercentage fee should be 0.1%
        double amount = 200;
        double balance = 9000;
        boolean student = false;
        double fee = 0.001;
        //calculateDepositInterest returns fee*amount must check for this value in assertEquals
        double interest = fee*amount;
        assertEquals(interest,calculator.calculateDepositInterest(amount,balance,student));
    }
}
