
public class YourFirstAccount {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // Write your program here

        Account artosAccount = new Account("Arto's account", 100.00);

        artosAccount.deposit(20);
        //System.out.println("The balance of Arto's other account is now: " + artosAccount.balance());

        System.out.println(artosAccount);
    }
}
