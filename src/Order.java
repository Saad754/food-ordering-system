import java.util.ArrayList;
import java.util.List;


public class Order {
    private List <MenuItem> items = new ArrayList<>() ;
    private NotificationChannel _channel;
    private PaymentMethod _paymentMethod;
    private Customer _customer;
    private double totalPrice = 0;

    public Order(Customer customer){
        _customer=customer;
    }

    public void addItem(MenuItem item){
        items.add(item);
    }
    public double calculateTotal(){
        totalPrice = 0 ;
        for (MenuItem item : items){
            totalPrice += item.getPrice();
        }
        return totalPrice;
    }
    public void printSummary(){
        double total = calculateTotal();
        System.out.println("Order for: " + _customer.getName());
        for (MenuItem item : items){
            System.out.println("Name : " + item.getName());
        }
        System.out.println("Total price : " + total);
    }
    public void checkout(NotificationChannel channel, PaymentMethod paymentMethod ){
        double total = calculateTotal();
        _paymentMethod = paymentMethod;
        _channel = channel;
        _paymentMethod.pay(total);
        _channel.sendMessage("Your order total is " + total + ". Thank you");
    }
}
