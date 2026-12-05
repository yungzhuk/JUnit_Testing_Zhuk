import io.qameta.allure.Epic;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Epic("Банковские операции")
public class PiggyBankTest {
    PiggyBank piggyBank;

    @BeforeEach
    public void setUp() {
        piggyBank = new PiggyBank();
    }

    @DisplayName("Пополнение счета")
    @Test
    void depositTest() {
        piggyBank.deposit(200);
        assertEquals(200, piggyBank.getBalance(), "Должно быть 200");
    }

    @DisplayName("Пополнение на отрицальное число")
    @Test
    void negativeDepositTest() {
        assertThrows(ArithmeticException.class,
        () -> piggyBank.deposit(-200));
    }

    @DisplayName("Списание со счета")
    @Test
    void withdrawTest() {
        piggyBank.deposit(300);
        piggyBank.withdraw(200);
        assertEquals(100, piggyBank.getBalance(), "Должно быть 100");
    }

    @DisplayName("Списание со счета с балансом 0")
    @Test
    void withdrawFromEmptyAccountTest() {
        assertThrows(ArithmeticException.class,
                () -> piggyBank.withdraw(100));
    }

    @DisplayName("Списание суммы больше, чем есть на счету")
    @Test
    void withdrawMoreThanBalanceTest() {
        piggyBank.deposit(100); // Кладем 100
        assertThrows(ArithmeticException.class,
                () -> piggyBank.withdraw(200));

        assertEquals(100, piggyBank.getBalance(), "Баланс не должен меняться при ошибке");
    }

    @AfterEach
    void tearDown() {
        piggyBank = null;
    }

}
