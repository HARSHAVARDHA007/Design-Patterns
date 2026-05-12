package strategypattern.payment.interfaces;

  public interface PaymentStrategy {
    double calculatePaymentFees(double bill);
    String currentPaymentMethod();
  }
