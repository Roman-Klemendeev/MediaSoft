public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Рома");
        BankAccount acc2 = new BankAccount("Валера");

        System.out.println("Созданы счета");
        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println("\nПополнение acc1 на 1000");
        System.out.println("Результат: " + acc1.deposit(1000));
        System.out.println("Баланс acc1: " + acc1.getBalance());

        System.out.println("\nСнятие с acc1 300");
        System.out.println("Результат: " + acc1.withdraw(300));
        System.out.println("Баланс acc1: " + acc1.getBalance());

        System.out.println("\nПеревод 200 с acc1 на acc2");
        System.out.println("Результат: " + acc1.transfer(acc2, 200));
        System.out.println("Баланс acc1: " + acc1.getBalance());
        System.out.println("Баланс acc2: " + acc2.getBalance());

        System.out.println("\nБлокируем acc1 и пробуем операции");
        acc1.setBlocked(true);
        System.out.println("Пополнение acc1 на 100: " + acc1.deposit(100));   
        System.out.println("Снятие с acc1 50: " + acc1.withdraw(50));         
        System.out.println("Перевод с acc1 на acc2 10: " + acc1.transfer(acc2, 10)); 

        System.out.println("\n=== Сравнение счетов (equals) ===");
        System.out.println("acc1.equals(acc2): " + acc1.equals(acc2));
        
    }
}