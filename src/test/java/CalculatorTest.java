import io.qameta.allure.Epic;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Epic("Калькулятор Тесты")
public class CalculatorTest {
    Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @Test
    @DisplayName("Сложение")
    void addTest() {
        int add_result = calculator.add(3, 2);
        assertEquals(5, add_result, "Должно быть 5");
    }

    @Test
    @DisplayName("Вычитание")
    void subtractTest() {
        int subtract_result = calculator.subtract(6, 2);
        assertEquals(4, subtract_result, "Должно быть 4");
    }

    @Test
    @DisplayName("Умножение")
    void multiplyTest() {
        int multiply_result = calculator.multiply(5, 5);
        assertEquals(25, multiply_result, "Должно быть 25");
    }

    @Test
    @DisplayName("Деление")
    void divideTest() {
        double divide_result = calculator.divide(10, 2);
        assertEquals(5, divide_result, "Должно быть 5");
    }

    @Test
    @DisplayName("Деление на 0")
    void divideByZeroTest() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(5, 0));
    }

}
