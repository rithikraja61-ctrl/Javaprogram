public abstract class Account extends BaseMethod implements AccountInterface {

   public void depositAmount(int depositAmount) {
        this.setbalance(this.getbalance() +depositAmount);
    }

   public void withdrawAmount(int withdrawAmount) {
        if (withdrawAmount < this.getbalance()) {
            this.setbalance(this.getbalance()-withdrawAmount);
        } else {
            System.out.println("YOUR ACCOUNT BALANCE IS LOW");
        }

    }
}
