public class BPI_Atm {
    public static void main(String[] args) {

        ATMDispenseChain atmDispenser = new ATMDispenseChain();

        int amount = 20; // Change amount here

        if (amount % 10 != 0) {
            System.out.println("Amount should be in multiples of 10.");
            return;
        }

        atmDispenser.dispense(new Currency(amount));
    }
}