package strategypattern.payment.implementations;

import strategypattern.payment.interfaces.PaymentStrategy;

public class CreditCardPayment implements PaymentStrategy {

  @Override
  public double calculatePaymentFees(double billAmount) {
    System.out.println("You are using your credit card , we levie 5% fee on this payment method");
    double totalBill = billAmount + 0.05 * (double)billAmount;
    return totalBill;
  }

  @Override
  public String currentPaymentMethod() {
    return "Credit card";
  }

}