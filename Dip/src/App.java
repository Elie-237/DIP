import DIP1.CardPayment;
import DIP1.CheckOutService;
import DIP1.PaymentMethod;
import DIP1.WalletPayment;
import DIP1.MobileMoneyPayment;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        // paiement bancaire
        PaymentMethod cardPayment = new CardPayment();
        CheckOutService checkOutService1 = new CheckOutService(cardPayment);
        checkOutService1.payer(100000.0);

        // paiement mobile money
        PaymentMethod mobileMoneyPayment = new MobileMoneyPayment();   
        CheckOutService checkOutService2 = new CheckOutService(mobileMoneyPayment);
        checkOutService2.payer(50000.0);

        // paiement portefeuille électronique
        PaymentMethod walletPayment = new WalletPayment();
        CheckOutService checkOutService3 = new CheckOutService(walletPayment);
        checkOutService3.payer(75000.0);
    }
}
