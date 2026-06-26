import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Objects;

public class BankAccount {
    private String ownerName;
    private int balance;
    private LocalDateTime openingDate;
    private boolean isBlocked;
    private String number; 

    // Конструктор с одним параметром
    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        this.openingDate = LocalDateTime.now();
        this.isBlocked = false;
        generateNumber();
    }

    // Генерация 8-значного номера счёта
    private void generateNumber() {
        StringBuilder sb = new StringBuilder(8);
        for (int i = 0; i < 8; i++) {
            sb.append(ThreadLocalRandom.current().nextInt(0, 10));
        }
        this.number = sb.toString();
    }

    // Методы
    public boolean deposit(int amount) {
        if (isBlocked || amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(int amount) {
        if (isBlocked || amount <= 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer(BankAccount otherAccount, int amount) {
        // Проверки
        if (otherAccount == null || isBlocked || otherAccount.isBlocked
                || amount <= 0 || balance < amount) {
            return false;
        }
        // Снимаем с текущего
        if (!this.withdraw(amount)) {
            return false; // не должно произойти, но на всякий случай
        }
        // Зачисляем на другой
        if (!otherAccount.deposit(amount)) {
            this.balance += amount;
            return false;
        }
        return true;
    }

    // Геттеры/сеттеры
    public String getOwnerName() { return ownerName; }
    public int getBalance() { return balance; }
    public LocalDateTime getOpeningDate() { return openingDate; }
    public boolean isBlocked() { return isBlocked; }
    public String getNumber() { return number; }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    // Допки
    @Override
    public String toString() {
        return "BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                ", openingDate=" + openingDate +
                ", isBlocked=" + isBlocked +
                ", number='" + number + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(number, that.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}