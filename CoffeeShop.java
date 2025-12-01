// 5. Demo
public class CoffeeShop {
    public static void main(String[] args) {
        // Base coffee
        Coffee order1 = new BlackCoffee();
        System.out.println(order1.getDescription() + " | Cost: ₱ " + order1.getCost());

        // Black Coffee + Milk
        Coffee order2 = new Milk(new BlackCoffee());
        System.out.println(order2.getDescription() + " | Cost: ₱ " + order2.getCost());

        // Black Coffee + Milk + Caramel Syrup
        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.println(order3.getDescription() + " | Cost: ₱ " + order3.getCost());

        // Black Coffee + Sugar + Whipped Cream + Caramel Syrup
        Coffee order4 = new CaramelSyrup(new WhippedCream(new Sugar(new BlackCoffee())));
        System.out.println(order4.getDescription() + " | Cost: ₱ " + order4.getCost());
    }
}
