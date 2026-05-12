package strategypattern.payment.implementations;

import strategypattern.payment.interfaces.PaymentStrategy;

public class UPIPayment implements PaymentStrategy{

  @Override
  public double calculatePaymentFees(double bill) {
    System.out.println("you are using UPI to make the payment we charge 1% nothing for this");
    double totalBill = bill + 0.01*(double)bill;
    return totalBill ;
  }

  @Override
  public String currentPaymentMethod() {
    return "UPI Payment";
  }
  
}
