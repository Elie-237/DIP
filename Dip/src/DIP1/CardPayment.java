package DIP1;

public class CardPayment implements PaymentMethod {
    @Override
    public void payer(double montant) {
        System.out.println("Paiement par carte de " + montant + " FCFA.");
    }

}
