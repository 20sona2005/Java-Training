
package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@Tag("regression")
class LoanEligibilityTest {

    LoanEligibility loan;

    @BeforeEach
    void setUp() {
        loan = new LoanEligibility();
        System.out.println("Test started");
    }

    @AfterEach
    void tearDown() {
        loan = null;
        System.out.println("Test completed");
    }

    // Rule 1: Credit Score Tests

    @ParameterizedTest
    @Tag("smoke")
    @CsvSource({
            "800, true",
            "700, true",
            "650, true",
            "600, false",
            "400, false"
    })
    @DisplayName("Check credit score eligibility")
    void testCreditScore(int score, boolean expected) {
        assertEquals(expected, loan.isCreditScoreEligible(score));
    }

    @ParameterizedTest
    @ValueSource(ints = {-100, 0, 901})
    @DisplayName("Check invalid credit score")
    void testInvalidCreditScore(int score) {
        assertThrows(IllegalArgumentException.class,
                () -> loan.isCreditScoreEligible(score));
    }

    // Rule 2: Age Tests

    @ParameterizedTest
    @CsvSource({
            "25, true",
            "40, true",
            "60, true",
            "18, false",
            "65, false"
    })
    @DisplayName("Check age eligibility")
    void testAge(int age, boolean expected) {
        assertEquals(expected, loan.isAgeEligible(age));
    }

    @Test
    @DisplayName("Check invalid age")
    void testInvalidAge() {
        assertThrows(IllegalArgumentException.class,
                () -> loan.isAgeEligible(0));
    }

    // Rule 3: Income Tests

    @ParameterizedTest
    @CsvSource({
            "50000, true",
            "25000, true",
            "20000, false"
    })
    @DisplayName("Check income eligibility")
    void testIncome(double income, boolean expected) {
        assertEquals(expected, loan.isIncomeEligible(income));
    }

    @Test
    @DisplayName("Check negative income")
    void testInvalidIncome() {
        assertThrows(IllegalArgumentException.class,
                () -> loan.isIncomeEligible(-1000));
    }

    // Rule 4: Employment Tests

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 5, 10})
    @DisplayName("Check employment eligibility")
    void testEmployment(int years) {
        assertTrue(loan.isEmploymentEligible(years));
    }

    @Test
    @DisplayName("Check zero employment duration")
    void testZeroEmployment() {
        assertFalse(loan.isEmploymentEligible(0));
    }

    // Rule 5: Existing Loan Tests

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    @DisplayName("Check existing loan eligibility")
    void testExistingLoans(int count) {
        assertTrue(loan.isExistingLoansEligible(count));
    }

    @Test
    @DisplayName("Check too many existing loans")
    void testTooManyLoans() {
        assertFalse(loan.isExistingLoansEligible(3));
    }

    @Test
    @DisplayName("Check invalid loan count")
    void testInvalidLoanCount() {
        assertThrows(IllegalArgumentException.class,
                () -> loan.isExistingLoansEligible(-1));
    }

    // Rule 6: Loan Amount Tests

    @ParameterizedTest
    @CsvSource({
            "100000, true",
            "500000, true",
            "1000000, true",
            "1200000, false"
    })
    @DisplayName("Check loan amount eligibility")
    void testLoanAmount(double amount, boolean expected) {
        assertEquals(expected, loan.isLoanAmountEligible(amount));
    }

    @Test
    @DisplayName("Check negative loan amount")
    void testInvalidLoanAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> loan.isLoanAmountEligible(-50000));
    }

    // Grouped Assertions

    @Test
    @Tag("smoke")
    @DisplayName("Check multiple loan eligibility rules together")
    void testAllLoanRules() {
        assertAll(
                () -> assertTrue(loan.isCreditScoreEligible(750)),
                () -> assertTrue(loan.isAgeEligible(30)),
                () -> assertTrue(loan.isIncomeEligible(50000)),
                () -> assertTrue(loan.isEmploymentEligible(3)),
                () -> assertTrue(loan.isExistingLoansEligible(1)),
                () -> assertTrue(loan.isLoanAmountEligible(500000))
        );
    }

    // Disabled Test

    @Test
    @Disabled("Disabled temporarily to demonstrate JUnit 5 Disabled annotation")
    @DisplayName("Demonstrate disabled test")
    void testDisabledExample() {
        assertTrue(loan.isCreditScoreEligible(750));
    }
}
