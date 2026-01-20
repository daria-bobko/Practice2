import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    class BankAccountTest {
        @Test
        void depositShouldIncreaseBalance() {
            BankAccount account = new BankAccount("BGF674", 5364);
            account.deposit(508);

            System.out.println(account.getBalance());

        }
    }




