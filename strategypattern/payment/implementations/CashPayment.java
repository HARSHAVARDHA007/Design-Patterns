package strategypattern.payment.implementations;

import strategypattern.payment.interfaces.PaymentStrategy;

public class CashPayment implements PaymentStrategy{

  @Override
  public double calculatePaymentFees(double bill) {
    System.out.println("Cash Payment has 0 fees");
    return bill;
  }

  @Override
  public String currentPaymentMethod() {
    return "Cash payment";
  }
  
}
