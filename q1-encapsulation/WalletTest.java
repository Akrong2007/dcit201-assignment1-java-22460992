// Name: Ebenezer Akrong | Student ID: 22460992 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Negative deposit: " + ama.deposit(-10));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(2500, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Withdrawal above balance: " + kojo.withdraw(2000, "5678"));
        System.out.println("Withdrawal above daily limit: " + ama.withdraw(1600, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Invalid new PIN: " + ama.changePin("4321", "12"));
        System.out.println("Old PIN after change: " + ama.withdraw(100, "1234"));
        System.out.println("New PIN after change: " + ama.withdraw(100, "4321"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "4321"));

        try {
            new MoMoWallet("Invalid Number", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Invalid PIN", "0241111111", "123");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kojo);
    }
}
