package bankaccount;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.EnumSource;
import transaction.Transaction;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account;

    @Nested
    class DepositTests {

        @BeforeEach void beforeEach () {
            account = new BankAccount();
            BigDecimal expectedStart = new BigDecimal("0.00");
            assertEquals(expectedStart, account.getBalance());
        }

        @Test
        void depositing100() {
            account.deposit(new BigDecimal("100.00"));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @Test
        void depositType() {
            account.deposit(new BigDecimal("100.00"));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
            assertEquals(Transaction.TransactionType.DEPOSIT, account.getTransactions().get(0).getCurrentType());
        }

        @RepeatedTest(10)
        void depositing100Repeated() {
            account.deposit(new BigDecimal("100.00"));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @Test
        void depositing100FiveTimes() {
            for (int index = 0; index < 5;index++){
                account.deposit(new BigDecimal("100.00"));
            }
            BigDecimal expected = new BigDecimal("500.00");
            assertEquals(expected, account.getBalance());
            assertEquals(5, account.getTransactions().size());
        }

        @Test
        void depositingZero() {
            account.deposit(BigDecimal.ZERO);
            BigDecimal expected = new BigDecimal("0.00");
            assertEquals(expected, account.getBalance());
            assertEquals(0, account.getTransactions().size());
        }

        @Test
        void depositingNegativeAmount() {
            account.deposit(new BigDecimal("-100"));
            BigDecimal expected = new BigDecimal("0.00");
            assertEquals(expected, account.getBalance());
            assertEquals(0, account.getTransactions().size());
        }

        @Test
        void depositingMoreThanTwoDecimals() {
            account.deposit(new BigDecimal("100.005"));
            BigDecimal expected = new BigDecimal("0.00");
            assertEquals(expected, account.getBalance());
            assertEquals(0, account.getTransactions().size());
        }

        @ParameterizedTest
        @EnumSource(
                value = Transaction.TransactionType.class,
                mode = EnumSource.Mode.EXCLUDE,
                names = {"DEPOSIT", "TRANSFERDESTINATION"}
        ) void rejectIncorrectTypes(Transaction.TransactionType type){
            account.deposit(new BigDecimal("100.00"));
            account.deposit(new BigDecimal("50"),type);

            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

    }

    @Nested
    class WithdrawTests {
        @BeforeEach void beforeEach() {
            account = new BankAccount();
            BigDecimal expectedStart = new BigDecimal("0.00");
            assertEquals(expectedStart, account.getBalance());
            account.deposit(new BigDecimal("100.00"));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
        }

        @Test
        void testWithdraw50() {
            assertTrue(account.withdraw(new BigDecimal("50.00")));
            BigDecimal expected = new BigDecimal("50.00");
            assertEquals(expected, account.getBalance());
            assertEquals(2, account.getTransactions().size());
        }

        @Test
        void withDrawType() {
            account.withdraw(new BigDecimal("50.00"));
            BigDecimal expected = new BigDecimal("50.00");
            assertEquals(expected, account.getBalance());
            assertEquals(2, account.getTransactions().size());
            assertEquals(Transaction.TransactionType.WITHDRAW, account.getTransactions().get(1).getCurrentType());
        }

        @Test
        void testWithdrawNegative() {
            assertFalse(account.withdraw(new BigDecimal("-50")));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @RepeatedTest(10)
        void withdrawing10Repeated() {
            assertTrue(account.withdraw(new BigDecimal("10.00")));
            BigDecimal expected = new BigDecimal("90.00");
            assertEquals(expected, account.getBalance());
            assertEquals(2, account.getTransactions().size());
        }

        @Test
        void withdrawing10FiveTimes() {
            for (int index = 0; index < 5;index++){
                assertTrue(account.withdraw(new BigDecimal("10.00")));
            }
            BigDecimal expected = new BigDecimal("50.00");
            assertEquals(expected, account.getBalance());
            assertEquals(6, account.getTransactions().size());
        }

        @Test
        void testWithdrawOverBalance() {
            assertFalse(account.withdraw(new BigDecimal("120.00")));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @Test
        void testWithdrawZero() {
            assertFalse(account.withdraw(BigDecimal.ZERO));
            assertFalse(account.withdraw(new BigDecimal("0.0")));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @Test
        void withdrawingMoreThanTwoDecimals() {
            assertFalse(account.withdraw(new BigDecimal("50.005")));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }

        @ParameterizedTest
        @EnumSource(
                value = Transaction.TransactionType.class,
                mode = EnumSource.Mode.EXCLUDE,
                names = {"WITHDRAW", "TRANSFERSOURCE"}
        ) void rejectIncorrectTypes(Transaction.TransactionType type){
            account.withdraw(new BigDecimal("50"),type);
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, account.getBalance());
            assertEquals(1, account.getTransactions().size());
        }
    }
    @Nested
    class TransferTests {
        BankAccount accountSource = new BankAccount();
        BankAccount accountDestination = new BankAccount();
        @BeforeEach void beforeEach() {
            BigDecimal expectedStart = new BigDecimal("0.00");
            assertEquals(expectedStart, accountSource.getBalance());
            accountSource.deposit(new BigDecimal("100.00"));
            BigDecimal expected = new BigDecimal("100.00");
            assertEquals(expected, accountSource.getBalance());
        }

        @Test
        void transferMoney() {
            BigDecimal expected= new BigDecimal("50.00");
            assertTrue(accountSource.transferTo(new BigDecimal("50.00"), accountDestination));
            assertEquals(expected, accountSource.getBalance());
            assertEquals(expected, accountDestination.getBalance());
            assertEquals(Transaction.TransactionType.TRANSFERSOURCE, accountSource.getTransactions().get(1).getCurrentType());
            assertEquals(Transaction.TransactionType.TRANSFERDESTINATION, accountDestination.getTransactions().getFirst().getCurrentType());
        }

        @Test
        void transferToNull() {
            BigDecimal expected= new BigDecimal("100.00");
            assertFalse(accountSource.transferTo(new BigDecimal("50.00"), null));
            assertEquals(expected, accountSource.getBalance());
            assertEquals(1, accountSource.getTransactions().size());
        }
    }
}