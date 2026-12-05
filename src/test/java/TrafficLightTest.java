import io.qameta.allure.Epic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Светофор")
class TrafficLightTest {

    TrafficLight trafficLight;

    @BeforeEach
    void setUp() {
        trafficLight = new TrafficLight();
    }

    // Сценарий 1: корректный переход по циклу
    @Nested
    class WhenCurrentColorIsValid {

        @ParameterizedTest(name = "\"{0}\" -> ожидается следующий цвет по циклу")
        @ValueSource(strings = {"red", "green", "yellow"})
        void next_ShouldReturnNextColorInCycle(String current) {
            // ожидаемый результат — следующее значение в цикле
            String expected = switch (current) {
                case "red"    -> "green";
                case "green"  -> "yellow";
                case "yellow" -> "red";
                default -> throw new IllegalStateException("unreachable");
            };

            assertEquals(expected, trafficLight.next(current));
        }

        @Test
        void next_ShouldCompleteFullCycle() {
            // red -> green -> yellow -> red
            assertEquals("green",  trafficLight.next("red"));
            assertEquals("yellow", trafficLight.next("green"));
            assertEquals("red",    trafficLight.next("yellow"));
        }
    }

    // Сценарий 2: некорректный ввод
    @Nested
    class WhenCurrentColorIsInvalid {

        @ParameterizedTest(name = "неизвестный цвет: \"{0}\"")
        @ValueSource(strings = {"blue", "RED", "green ", " yellow", "r", "greenish"})
        void next_ShouldThrowForUnknownColor(String unknown) {
            assertThrows(IllegalArgumentException.class,
                    () -> trafficLight.next(unknown));
        }

        @ParameterizedTest(name = "null или пустая строка")
        @NullAndEmptySource
        void next_ShouldThrowForNullOrEmpty(String invalid) {
            assertThrows(IllegalArgumentException.class,
                    () -> trafficLight.next(invalid));
        }
    }
}