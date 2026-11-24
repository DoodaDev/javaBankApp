package bank;

import static org.junit.jupiter.api.Assertions.*;

import bankaccount.BankAccount;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;


class BankTest {
    Bank testBank = new Bank();
    BankAccount testUser = testBank.createUser("TestUser","123");
    BankAccount secondTestUser =testBank.createUser("SecondTestUser","123");

    @Nested
    class TransferTests {
        @BeforeEach
        void setUp () {
            testUser.deposit(new BigDecimal("100.00"));
            BigDecimal expectedStart = new BigDecimal("100.00");
            assertEquals(expectedStart, testUser.getBalance());
            testBank.login("TestUser","123");
        }

        @Test
        void transfer50 () {
            testBank.forwardingTransfer("SecondTestUser", new BigDecimal("50.00"));
             BigDecimal expected = new BigDecimal("50.00");
            assertEquals(expected, testUser.getBalance());
            assertEquals(expected, secondTestUser.getBalance());
            assertEquals(1, testUser.getTransactions().size());
            assertEquals(1, secondTestUser.getTransactions().size());

        }
    }
}