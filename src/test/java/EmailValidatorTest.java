import io.qameta.allure.Epic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Email валидатор")
public class EmailValidatorTest {

    private EmailValidator validator;

    @BeforeEach
    void setUp() {
        validator = new EmailValidator();
    }

    @DisplayName("Проверка емейлов")
    @ParameterizedTest(name = "[{index}] {0} -> {1}")
    @CsvSource({
            // ВАЛИДНЫЕ (true)
            "user@example.com, true",
            "user.name@example.com, true",
            "user+tag@example.com, true",
            "user_name@example.com, true",
            "a@b.co, true",
            "test123@mail.ru, true",
            "first.last@sub.domain.org, true",
            "USER@EXAMPLE.COM, true",
            "user%test@example.com, true",
            "u@e.io, true",

            // null / пустота (false)
            "null, false",
            "'', false",
            "'   ', false",

            //  нет @ (false)
            "userexample.com, false",
            "user.example.com, false",
            "user, false",
            "example.com, false",
            "user_at_example.com, false",
            "user[at]example.com, false",

            // @ в неверной позиции (false)
            "@example.com, false",
            "user@, false",

            //  пробелы (false)
            "'user @example.com', false",
            "'user@ example.com', false",
            "'user@example .com', false",
            "' user@example.com', false",
            "'user@example.com ', false",
            "'user name@example.com', false",
            "'user@exa mple.com', false",

            // нет точки после @ (false)
            "user@example, false",
            "user@localhost, false",
            "user@com, false",
            "user@domain, false",
            "user@example_com, false",

    })
    void isValidTest(String email, boolean expected) {
        assertEquals(expected, validator.isValid(email),
                () -> "Email: " + email);
    }
}