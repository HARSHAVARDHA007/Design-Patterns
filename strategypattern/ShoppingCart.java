package strategypattern;
import strategypattern.payment.implementations.CashPayment;
import strategypattern.payment.interfaces.PaymentStrategy;

public class ShoppingCart {
  
  PaymentStrategy paymentStrategy;
  int totalBill;

  public ShoppingCart() {
    // Default Payment Strategy
    paymentStrategy = new CashPayment();
  }

  public double getFinalBill(double bill) {
    return paymentStrategy.calculatePaymentFees(bill);
  }

  public void setPaymentStrategy(PaymentStrategy ps) {
    paymentStrategy = ps;
    System.out.println("Current payment mode is :" + this.paymentStrategy.currentPaymentMethod());
  }
}