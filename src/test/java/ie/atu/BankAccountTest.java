package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        account = new BankAccount("ACC12345","Rons",100);
        assertEquals("ACC12345",account.getAccNo());
        assertEquals("Rons",account.getName());
        assertEquals(100,account.getBalance());
    }

    @Test
    void constructorFailInit()
        {
        Exception es = assertThrows(IllegalArgumentException.class, ()->  new BankAccount("ACC12345","Rons",-100));
        assertEquals("Balance must be greater than 0.",es.getMessage());
        }

    @Test
    void depositSuccess()
    {
        account = new BankAccount("ACC12345","Rons",100);
        assertEquals(110,account.deposit(10));
    }

    @Test
    void depositFail()
    {
        new BankAccount("ACC12345","Rons",100);
        Exception es = assertThrows(IllegalArgumentException.class, ()-> account.deposit(-10));
        assertEquals("Deposit must be greater than 0.",es.getMessage());
    }

    @Test
    void withdrawSuccess()
    {
        account = new BankAccount("ACC12345","Rons",100);
        assertEquals(90,account.withdraw(10));
    }

    @Test
    void withdrawFail()
    {
        new BankAccount("ACC12345","Rons",100);
        Exception es = assertThrows(IllegalArgumentException.class, ()-> account.withdraw(-10));
        assertEquals("Withdrawal must be greater than 0.",es.getMessage());
    }
}
