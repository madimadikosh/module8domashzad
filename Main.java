// ===================== DECORATOR (CAFE) =====================

// Базовый интерфейс
interface Beverage {
    String getDescription();
    double cost();
}

// Базовые напитки
class Espresso implements Beverage {
    public String getDescription() {
        return "Espresso";
    }

    public double cost() {
        return 2.0;
    }
}

class Tea implements Beverage {
    public String getDescription() {
        return "Tea";
    }

    public double cost() {
        return 1.5;
    }
}

class Latte implements Beverage {
    public String getDescription() {
        return "Latte";
    }

    public double cost() {
        return 3.0;
    }
}

// Абстрактный декоратор
abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}

// Добавки
class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    public double cost() {
        return beverage.cost() + 0.5;
    }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    public double cost() {
        return beverage.cost() + 0.2;
    }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    public double cost() {
        return beverage.cost() + 0.7;
    }
}

// ===================== ADAPTER (PAYMENT) =====================

// Интерфейс
interface IPaymentProcessor {
    void processPayment(double amount);
}

// PayPal (уже есть)
class PayPalPaymentProcessor implements IPaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + "$ via PayPal");
    }
}

// Сторонний Stripe
class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Stripe transaction: " + totalAmount + "$");
    }
}

// Адаптер Stripe
class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripe = new StripePaymentService();

    public void processPayment(double amount) {
        stripe.makeTransaction(amount);
    }
}

// Доп сервис (для +балл)
class CryptoPaymentService {
    public void sendCrypto(double amount) {
        System.out.println("Crypto payment: " + amount + "$");
    }
}

// Адаптер Crypto
class CryptoPaymentAdapter implements IPaymentProcessor {
    private CryptoPaymentService crypto = new CryptoPaymentService();

    public void processPayment(double amount) {
        crypto.sendCrypto(amount);
    }
}

// ===================== MAIN =====================

public class Main {
    public static void main(String[] args) {

        // ===== DECORATOR TEST =====
        System.out.println("=== CAFE ORDER ===");

        Beverage drink = new Espresso();

        // добавки
        drink = new Milk(drink);
        drink = new Sugar(drink);
        drink = new WhippedCream(drink);

        System.out.println("Drink: " + drink.getDescription());
        System.out.println("Total cost: " + drink.cost() + "$");

        // ===== ADAPTER TEST =====
        System.out.println("\n=== PAYMENT ===");

        IPaymentProcessor payment;

        // PayPal
        payment = new PayPalPaymentProcessor();
        payment.processPayment(drink.cost());

        // Stripe
        payment = new StripePaymentAdapter();
        payment.processPayment(drink.cost());

        // Crypto (+балл)
        payment = new CryptoPaymentAdapter();
        payment.processPayment(drink.cost());
    }
}