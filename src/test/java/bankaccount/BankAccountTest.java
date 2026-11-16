package bankaccount;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import transaction.Transaction;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account;

    @Nested
    class DepositTests {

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

        @Test
        void depositType() {
            account.deposit(100.00);
            assertEquals(100.00, account.getBalance());
            assertEquals(1, account.getTransactions().size());
            assertEquals(Transaction.TransactionType.DEPOSIT, account.getTransactions().get(0).getCurrentType());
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
            assertEquals(5, account.getTransactions().size());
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
        void depositingMoreThanTwoDecimals() {
            account.deposit(100.005);
            assertEquals(0, account.getBalance());
            assertEquals(0, account.getTransactions().size());
        }

    }

    @Nested
    class WithdrawTests {
        @BeforeEach void beforeEach() {
            account = new BankAccount();
            assertEquals(0, account.getBalance());
            account.deposit(100);
            assertEquals(100, account.getBalance());
        }

        @Test
        void testWithdraw50() {
            assertTrue(account.withdraw(50.00));
            assertEquals(50.00, account.getBalance());
            assertEquals(2, account.getTransactions().size());
        }

        @Test
        void withDrawType() {
            account.withdraw(50.00);
            assertEquals(50.00, account.getBalance());
            assertEquals(2, account.getTransactions().size());
            assertEquals(Transaction.TransactionType.WITHDRAW, account.getTransactions().get(1).getCurrentType());
        }

        @Test
        void testWithdrawNegative() {
            assertFalse(account.withdraw(-50));
            assertEquals(100, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @RepeatedTest(10)
        void withdrawing10Repeated() {
            assertTrue(account.withdraw(10.00));
            assertEquals(90, account.getBalance());
            assertEquals(2, account.getTransactions().size());
        }

        @Test
        void withdrawing10FiveTimes() {
            for (int index = 0; index < 5;index++){
                assertTrue(account.withdraw(10.00));
            }
            assertEquals(50.00, account.getBalance());
            assertEquals(6, account.getTransactions().size());
        }

        @Test
        void testWithdrawOverBalance() {
            assertFalse(account.withdraw(120.00));
            assertEquals(100.00, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @Test
        void testWithdrawZero() {
            assertFalse(account.withdraw(0));
            assertEquals(100, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @Test
        void withdrawingMoreThanTwoDecimals() {
            assertFalse(account.withdraw(50.005));
            assertEquals(100.00, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }
    }
}