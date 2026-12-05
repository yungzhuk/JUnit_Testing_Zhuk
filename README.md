Задачи:

Задача 1. Калькулятор
Напишите класс Calculator с методами add, subtract, multiply, divide. Покройте его тестами.

Задача 2. Копилка
Напишите класс PiggyBank с методами deposit(int amount), withdraw(int amount) и getBalance(). Покройте его тестами.

Задача 3. Корзина покупок
Напишите класс ShoppingCart с методами addItem(String name, int price, int qty), removeItem(String name), getTotal(), getItemCount(). Покройте его тестами.

Задача 4. Параметризованный валидатор email
Напишите класс EmailValidator с методом isValid(String email). Он должен возвращать true для корректных email и false для некорректных (нет @, нет домена, пробелы и т.д.). Напишите один параметризованный тест на все случаи.

Задача 5. Светофор (@ParameterizedTest + @ValueSource + @Nested)
Напишите класс TrafficLight с методом next(String current) — возвращает следующий цвет по циклу: "red" → "green" → "yellow" → "red". Покройте его тестами.

Задача 6. Калькулятор скидок (@CsvSource + assertAll)
Напишите класс DiscountCalculator с методом apply(int price, int percent) — возвращает цену со скидкой. Покройте его параметризованными тестами.

Задача 7. Вывести отчет Allure по всем вышеуказанным задачам.

Задача со звёздочкой. Осуществить параллельный запуск тестов.
