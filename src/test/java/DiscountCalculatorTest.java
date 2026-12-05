import io.qameta.allure.Epic;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Скидки")
public class DiscountCalculatorTest {
    DiscountCalculator calculator;
    @BeforeEach
    void setUp(){
        calculator = new DiscountCalculator();
    }

    @DisplayName("Позитичные тесты")
    @ParameterizedTest
    @CsvSource({
            "100, 2, 98", // граница нижняя
            "100, 99, 1", // граница верхняя
            "100,  10,   90",
            "100, 20, 80",
            "100, 30, 70",
            "100, 40, 60",
            "100, 50, 50",
            "100, 60, 40",
            "100, 70, 30",
            "100, 80, 20",
            "100, 90, 10"
    })
    void positiveCalculatorApplyTest(int price, int percent, int expected) {
        int actual = calculator.apply(price, percent);
        assertAll(
                () -> assertEquals(expected, actual),
                () -> assertEquals(
                        price * (100 - percent) / 100.0,
                        actual,
                        // проверяем, что результат — корректное округление точного значения
                        () -> "result " + actual
                )
        );
    }

    @DisplayName("Негативные тесты")
    @ParameterizedTest
    @CsvSource({
        "-1, -1",
            "-10, 10",
            "10, -10",
            "0, 10",
            "10, 101",
    })
    void negativeCalculatorApplyTest(int price, int percent) {
        assertThrows(IllegalArgumentException.class,
        () -> calculator.apply(price, percent));
    }
}
