public class DiscountCalculator {
    public int apply(int price, int percent) {
        if (price <= 0) {
            throw new IllegalArgumentException("Цена товара должна быть больше 0");
        }
        if (percent < 1 || percent > 99) {
            throw new IllegalArgumentException("Скидка возможна от 1% до 99%");
        }
        return price - (int) Math.round(price * (percent / 100.0));
    }
}