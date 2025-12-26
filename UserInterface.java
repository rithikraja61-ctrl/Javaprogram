public interface UserInterface extends BaseMethodInterface {

    int getdepositAmount();
    int getwithdrawAmount();
    String getaccountType();
    public String getname();
    void setdepositAmount(int depositAmount);
    void setwithdrawAmount(int withdrawAmount);

    void setaccountType(String accountType);
}
