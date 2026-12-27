/**
 * Name: Phoebe Asase
 * Student ID: 22451642
 */
public class WalletTest {
    public static void main(String[] args) {

        try {
            new MoMoWallet("Bad Phone", "124567890", "1234");
            System.out.println("FAIL: Invalid phone accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS (invalid phone): " + e.getMessage());
        }

        try {
            new MoMoWallet("Bad PIN", "0241234567", "12a");
            System.out.println("FAIL: Invalid PIN accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS (invalid PIN): " + e.getMessage());
        }

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1111");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "2222");

        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Deposit 2000: " + ama.deposit(2000));
        System.out.println(ama);

        System.out.println("Withdraw wrong PIN: " + ama.withdraw(200, "9999"));
        System.out.println("Withdraw > balance: " + ama.withdraw(5000, "1111"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1111"));

        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1111"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 100, "1111"));
        System.out.println("Transfer 300 to Kwame: " + ama.transfer(kwame, 300, "1111"));


        System.out.println("Withdraw 4500 (exceeds daily limit): " + ama.withdraw(4500, "1111"));

        System.out.println("Change PIN wrong old: " + ama.changePin("0000", "3333"));
        System.out.println("Change PIN invalid new: " + ama.changePin("1111", "12"));
        System.out.println("Change PIN valid: " + ama.changePin("1111", "3333"));

        System.out.println(ama);
        System.out.println(kwame);
        System.out.println("Ama tx count: " + ama.getTransactionCount());
    }
}