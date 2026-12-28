package DIP1;

public class MobileMoneyPayment implements PaymentMethod {
    @Override
    public void payer(double montant) {
        System.out.println("Paiement par Mobile Money de " + montant + " FCFA.");
    }

}
