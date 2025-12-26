public class User extends BaseMethod implements UserInterface{
    int depositAmount,withdrawAmount;
    String accountType,name;

    public int getdepositAmount()
    {
        return this.depositAmount;
    }
    public int getwithdrawAmount()
    {
       return this.withdrawAmount;
    }
    public String getaccountType()
    {
        return this.accountType;
    }

    public void setdepositAmount(int depositAmount)
    {
        this.depositAmount=depositAmount;
    }
    public void setwithdrawAmount(int withdrawAmount)
    {
        this.withdrawAmount=withdrawAmount;
    }
    public void setaccountType(String accountType)
    {
        this.accountType=accountType;
    }

}
