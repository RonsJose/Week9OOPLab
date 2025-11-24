package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {

    BankAccount account;

    //Creates new instance
    @BeforeEach
    void setup()
    {
        account = new BankAccount();
    }

    //Test constructor success
    @Test
    void constructorInit()
    {
        account = new BankAccount("ACC12345","Rons",100); //Setting values
        assertEquals("ACC12345",account.getAccNo());//Retrieving values
        assertEquals("Rons",account.getName());
        assertEquals(100,account.getBalance());
    }

    //Test constructor fail
    @Test
    void constructorFailInit()
        {
        Exception es = assertThrows(IllegalArgumentException.class, ()->  new BankAccount("ACC12345","Rons",-100));
        assertEquals("Balance must be greater than 0.",es.getMessage());
        }

    //Test deposit success
    @Test
    void depositSuccess()
    {
        account = new BankAccount("ACC12345","Rons",100);
        assertEquals(110,account.deposit(10));
    }

    //Test deposit fail
    @Test
    void depositFail()
    {
        new BankAccount("ACC12345","Rons",100);
        Exception es = assertThrows(IllegalArgumentException.class, ()-> account.deposit(-10));
        assertEquals("Deposit must be greater than 0.",es.getMessage());
    }

    //Test withdraw success
    @Test
    void withdrawSuccess()
    {
        account = new BankAccount("ACC12345","Rons",100);
        assertEquals(90,account.withdraw(10));
    }

    //Test withdraw fail for numbers < 0
    @Test
    void withdrawFail()
    {
        new BankAccount("ACC12345","Rons",100);
        Exception es = assertThrows(IllegalArgumentException.class, ()-> account.withdraw(-100));
        assertEquals("Withdrawal must be greater than 0.",es.getMessage());
    }

    //Test withdraw fail for numbers > balance
    @Test
    void withdrawFailMaxNum()
    {
        new BankAccount("ACC12345","Rons",100);
        Exception es = assertThrows(IllegalArgumentException.class, ()-> account.withdraw(110));
        assertEquals("Withdrawal must be less than or equal to balance.",es.getMessage());
    }
}
