package bankaccount;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account;

    @Nested
    class DepositTets {

        @BeforeEach void beforeEach () {
            account = new BankAccount();
            assertEquals(0, account.getBalance());
        }

        @Test
        void depositing100() {
            account.deposit(100.00);
            assertEquals(100.00, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @RepeatedTest(10)
        void depositing100Repeated() {
            account.deposit(100.00);
            assertEquals(100, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @Test
        void depositing100FiveTimes() {
            for (int index = 0; index < 5;index++){
                account.deposit(100);
            }
            assertEquals(500.00, account.getBalance());
            assertEquals(10, account.getTransactions().size());
        }

        @Test
        void depositingZero() {
            account.deposit(0);
            assertEquals(0, account.getBalance());
            assertEquals(0, account.getTransactions().size());
        }

        @Test
        void depositingNegativeAmount() {
            account.deposit(-100);
            assertEquals(0, account.getBalance());
            assertEquals(0, account.getTransactions().size());
        }

        @Test
        void depositingWrongDecimal() {
            account.deposit(100.005);
            assertEquals(0, account.getBalance());
            assertEquals(0, account.getTransactions().size());
        }

    }

    @Nested
    class WithDrawTests {
        @BeforeEach void beforeEach() {
            account = new BankAccount();
            assertEquals(0, account.getBalance());
            account.deposit(100);
        }

        @Test
        void testWithdraw50() {
            assertEquals(100, account.getBalance());
            account.withdraw(50);
            assertEquals(50, account.getBalance());
            assertEquals(2, account.getTransactions().size());
        }

        @Test
        void testWithdrawNegative() {
            assertEquals(100, account.getBalance());
            account.withdraw(-50);
            assertEquals(100, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @Test
        void testWithdrawZero() {
            assertEquals(100, account.getBalance());
            account.withdraw(0);
            assertEquals(100, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }
    }
}