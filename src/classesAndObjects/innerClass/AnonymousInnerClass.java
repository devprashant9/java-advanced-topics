package classesAndObjects.innerClass;

public class AnonymousInnerClass {
    public static void main(String[] args) {

        // Step 3
        ShoppingCart shoppingCart = new ShoppingCart(150);
        shoppingCart.processPayment(new CreditCard()); // Need of Object, Thus Step 4

        // Anonymous Inner Class
        // We Don't Want To Create a Separate Implementation Class
        // We Want Something Short Way of Creating a Class
        // Defined and Instantiated On The Go
        // One Time Use

        shoppingCart.processPayment(new Payment() {
            @Override
            public void pay(double amount) {
                System.out.println("Amount Paid: " + amount);
            }
        }); // Creating Implementation Class on The Fly. This is Anonymous Class

        // Same Can Be Done Using Lambda Expression
        // Because Our Interface Has Only 1 Abstract Method
        shoppingCart.processPayment(amount -> {
            System.out.println("Using Lambda Expression");
        });
    }
}

// Step 2
class ShoppingCart {
    private final double totalAmount;

    public ShoppingCart(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void processPayment(Payment paymentMethod) {
        paymentMethod.pay(totalAmount);
    }
}

// Step 1
interface Payment {
    void pay(double amount);
}

// Step 4
class CreditCard implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Amount Paid");
    }
}
