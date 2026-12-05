import io.qameta.allure.Epic;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Корзина товаров")
public class ShoppingCartTest {
    ShoppingCart shoppingCart;

    @BeforeEach
    void setUp() { shoppingCart = new ShoppingCart();}

    @AfterEach
    void tearDown() { shoppingCart = null;}

    @DisplayName("Добавление в корзину")
    @Test
    void addItemTest() {
        shoppingCart.addItem("Банан", 100, 5);
        assertAll("Проверка добавления",
                () -> assertEquals(5, shoppingCart.getItemCount(), "Должно быть 5"),
                () ->  assertEquals(500, shoppingCart.getTotal(), "Должно быть 100")
        );
    }

    @Test
    @DisplayName("Добавление нескольких разных товаров")
    void addMultipleItemsTest() {
        shoppingCart.addItem("Яблоко", 50, 2);
        shoppingCart.addItem("Банан", 30, 3);

        assertAll("Проверка смешанной корзины",
                () -> assertEquals(5, shoppingCart.getItemCount(), "Всего 5 штук товаров"),
                () -> assertEquals(190, shoppingCart.getTotal(), "Общая сумма 190")
        );
    }

    @DisplayName("Добавление товара с ценой и количеством 0")
    @Test
    void addItemsZeroQtyTest() {
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCart.addItem("Яблоко", 0, 0);
        }, "Должно выброситься исключение при количестве 0");
    }

    @DisplayName("Удаление товара по имени")
    @Test
    void removeItemTest() {
        shoppingCart.addItem("Груша", 100, 5);
        shoppingCart.addItem("Яблоко", 50, 2);
        shoppingCart.removeItem("Груша");

        assertAll("Проверка после удаления",
                () -> assertEquals(100, shoppingCart.getTotal(), "Должно быть 100"),
                () -> assertEquals(2, shoppingCart.getItemCount(), "Количество должно быть 2")
        );
    }

    @DisplayName("Удаление несуществующего товара")
    @Test
    void removeFakeItemTest() {
        shoppingCart.addItem("Арбуз", 200, 3);
        shoppingCart.removeItem("Дыня");

        assertEquals(600, shoppingCart.getTotal(), "Сумма в корзине не должна меняться");
    }

    @DisplayName("Пустая корзина")
        @Test
        void emptyCartTest() {
            assertAll("Должно быть все 0",
                    () -> assertEquals(0, shoppingCart.getTotal(), "Должно быть 0"),
                    () -> assertEquals(0, shoppingCart.getItemCount(), "Должно быть 0")
            );
        }
    }

