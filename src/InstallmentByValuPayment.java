public class InstallmentByValuPayment implements PaymentMethod{
    private int _numberOfInstallments;

    public InstallmentByValuPayment(int numberOfInstallments){
        set_numberOfInstallments(numberOfInstallments);
    }

    public void pay(double amount) {
        System.out.println("Paid " + amount + " in " + _numberOfInstallments + " installments. Each installment is : " + amount/_numberOfInstallments);
    }

    public int get_numberOfInstallments() {
        return _numberOfInstallments;
    }

    public void set_numberOfInstallments(int _numberOfInstallments) {
        this._numberOfInstallments = _numberOfInstallments;
    }
}
