package DIP1;

public class WalletPayment implements PaymentMethod {
    @Override
    public void payer(double montant) {
        System.out.println("Paiement par portefeuille électronique de " + montant + " FCFA.");
    }

}
