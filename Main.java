public class Main {
    public static void main(String args[])
    {
        UserInterface user1=new User();
        UserInterface user2=new User();
        CurrentAccountInterface ca=new CurrentAccount();
        SavingsAccountInterface sa=new SavingsAccount();
        user1.setaccountType("CurrentAccount");
        user1.setdepositAmount(10000);
        user1.setwithdrawAmount(500);
        user1.setname("User 1");
        user1.setaccountNumber(1234567);
        user2.setaccountType("SavingsAccount");
        user2.setdepositAmount(50000);
        user2.setwithdrawAmount(500);
        user2.setname("User 2");
        user2.setaccountNumber(1234567);
        if(user1.getaccountType()=="CurrentAccount")
        {
            ca.setaccountNumber(user1.getaccountNumber());
            ca.setname(user1.getname());
            ca.depositAmount(user1.getdepositAmount());
            user1.setbalance(ca.getbalance());
            System.out.println(ca.getname());
            System.out.println(user1.getaccountType());
            System.out.println("Deposited :"+user1.getdepositAmount());
            System.out.println(user1.getdepositAmount());
            System.out.println("Balance :");
            System.out.println(user1.getbalance());
            ca.enableOverdraft();
        }
        else if(user2.getaccountType()=="CurrentAccount")
        {
            ca.setaccountNumber(user2.getaccountNumber());
            ca.setname(user2.getname());
            ca.depositAmount(user2.getdepositAmount());
            user2.setbalance(ca.getbalance());
            System.out.println(ca.getname());
            System.out.println(user2.getaccountType());
            System.out.println("Deposited :");
            System.out.println(user1.getdepositAmount());
            System.out.println("Balance :");
            System.out.println(ca.getbalance());
            ca.enableOverdraft();
        }
        System.out.println("--------------------------------------------------------");
        if(user1.getaccountType()=="SavingsAccount")
        {
            sa.setaccountNumber(user1.getaccountNumber());
            sa.setname(user1.getname());
            sa.depositAmount(user1.getdepositAmount());
            System.out.println(user1.getname());
            System.out.println(user1.getaccountType());
            System.out.println("Deposited :");
            System.out.println(user1.getdepositAmount());
            System.out.println("Balance :");
            System.out.println(sa.getbalance());
            sa.createFixedDeposit();
        }
        else if(user2.getaccountType()=="SavingsAccount")
        {
            sa.setaccountNumber(user2.getaccountNumber());
            sa.setname(user2.getname());
            sa.depositAmount(user2.getdepositAmount());
            System.out.println(sa.getname()+" :");
            System.out.println(user2.getaccountType());
            System.out.println("Deposited :");
            System.out.println(user2.getdepositAmount());
            System.out.println("Balance :");
            System.out.println(sa.getbalance());
            sa.createFixedDeposit();
        }
    }
}
