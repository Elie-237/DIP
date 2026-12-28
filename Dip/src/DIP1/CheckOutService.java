package DIP1;

public class CheckOutService {
    private PaymentMethod paymentMethod;

    public CheckOutService(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void payer(double montant) {
        paymentMethod.payer(montant);
    }
}
