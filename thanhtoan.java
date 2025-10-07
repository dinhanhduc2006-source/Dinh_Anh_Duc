import java.util.*;

interface PaymentMethod { void pay(double amount); }
class CashPayment implements PaymentMethod {
    public void pay(double amount) { System.out.println("Thanh toán tiền mặt: " + amount + " VND"); }
}
class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) { System.out.println("Thanh toán thẻ tín dụng: " + amount + " VND"); }
}
class MomoPayment implements PaymentMethod {
    public void pay(double amount) { System.out.println("Thanh toán MoMo: " + amount + " VND"); }
}

class Product {
    String name; double price; String type;
    Product(String name, double price, String type) {
        this.name = name; this.price = price; this.type = type;
    }
    public String toString() { return "[" + type + "] " + name + " - " + price + " VND"; }
}

class Order {
    List<Product> list = new ArrayList<>();
    PaymentMethod payMethod;
    void add(Product p) { list.add(p); }
    void setPay(PaymentMethod pm) { payMethod = pm; }
    void checkout() {
        double total = 0;
        for (Product p : list) { System.out.println(p); total += p.price; }
        System.out.println("Tổng: " + total + " VND");
        if (payMethod != null) payMethod.pay(total);
        else System.out.println("Chưa chọn phương thức thanh toán!");
    }
}

public class thanhtoan {
    public static void main(String[] args) {
        Order o = new Order();
        o.add(new Product("Điện thoại Samsung", 12000000, "Điện tử"));
        o.add(new Product("Bánh quy Oreo", 45000, "Thực phẩm"));
        o.add(new Product("Sữa tươi Vinamilk", 32000, "Thực phẩm"));
        o.setPay(new MomoPayment());
        o.checkout();
    }
}
