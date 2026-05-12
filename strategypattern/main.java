package strategypattern;

import java.util.Scanner;

import strategypattern.payment.implementations.CreditCardPayment;

class Main {
  public static void main (String[] args) {
    System.out.println();
    ShoppingCart sc = new ShoppingCart();
    double bill = 0;
    bill = sc.getFinalBill(1000);
    System.out.println(bill);
    sc.setPaymentStrategy(new CreditCardPayment());
    bill = sc.getFinalBill(1000);
    System.out.println(bill);
  }
}