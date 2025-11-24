package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankAccountTest {

    BankAccount account;

    @BeforeEach
    void setup()
    {
        account = new BankAccount();
    }

    @Test
    void constructorInit()
    {
        account = new BankAccount("ABC12345","Rons",100);
        assertEquals("ABC12345",account.getAccNo());
        assertEquals("Rons",account.getName());
        assertEquals(100,account.getBalance());
    }
}
