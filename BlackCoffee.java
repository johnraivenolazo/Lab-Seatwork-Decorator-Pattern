// 2. The Concrete Component
public class BlackCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Black Coffee";
    }

    @Override
    public double getCost() {
        return 100.00; // ₱ 100.00
    }
}
