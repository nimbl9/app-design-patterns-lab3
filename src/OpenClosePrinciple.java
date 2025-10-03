interface DiscountStrategy {
    double applyDiscount(double amount);
}

class RegularDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        System.out.println("========================");
        System.out.println("обычный клиент, без скидки");
        return amount;
    }
}

class SilverDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        System.out.println("========================");
        System.out.println("клиент со статусом silver, скидка 10%");
        return amount * 0.9;
    }
}

class GoldDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        System.out.println("========================");
        System.out.println("клиент со статусом gold, скидка 20%");
        return amount * 0.8;
    }
}

class DiscountCalculator {
    public double calculateDiscount(DiscountStrategy strategy, double amount) {
        double result = strategy.applyDiscount(amount);
        System.out.println("итоговая сумма: " + result);
        return result;
    }
}