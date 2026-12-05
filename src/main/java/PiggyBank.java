public class PiggyBank {
    private double balance = 0;

    public void deposit(int amount) {
        if(amount < 0) {
            throw new ArithmeticException("Пополнение не может быть отрицательным");
        }
        balance += amount;
    }

    public void withdraw(int amount) {
        if(balance == 0) {
            throw new ArithmeticException("На счету нет средств. Баланс не может быть отрицательным");
        }

        if (balance < amount) {
            throw new ArithmeticException("Недостаточно средств. Баланс не может быть отрицательным");
        }

        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "PiggyBank{" +
                "balance=" + balance +
                '}';
    }
}
