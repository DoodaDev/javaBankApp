package bank;

import static org.junit.jupiter.api.Assertions.*;

import bankaccount.BankAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;


class BankTest {
    private BankAccount account;

    @Nested
    class TransferTests {
        @BeforeEach
        void setUp () {
            account = new BankAccount();
            BigDecimal expectedStart = new BigDecimal("100.00");
            assertEquals(expectedStart, account.getBalance());
        }
    }
}