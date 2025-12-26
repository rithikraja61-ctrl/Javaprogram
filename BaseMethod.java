
public abstract class BaseMethod implements BaseMethodInterface {
    private int accountNumber,balance;
     private  String name;
        public void setname(String name)
        {
            this.name=name;
        }
        public int getbalance() {
            return this.balance;
        }
        public void setbalance(int balance){this.balance=balance;}
        public String getname()
        {
            return this.name;
        }
        public void setaccountNumber(int accountNumber)
        {
            this.accountNumber= accountNumber;
        }
        public int getaccountNumber()
        {
            return this.accountNumber;
        }

    }

