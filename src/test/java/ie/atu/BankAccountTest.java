package ie.atu;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankAccountTest {

    BankAccount account;

    @BeforeEach
    void setup()
    {
        account = new BankAccount();
    }

}
