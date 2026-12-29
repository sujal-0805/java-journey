public class WalletService {
    public static void main(String[] args) {
        int balance = 2000;
        int successfulPayments = 0;
        for (int i = 1; i <= 5; i++) {
            int amount = 100 * (i * 2);
            int fee = calculateFee(amount);
            int totalAmount = amount + fee;
            if (canPay(balance, totalAmount)) {
                balance = deduct(balance, totalAmount);
                printReceipt(amount, fee, balance);
                successfulPayments++;
            } else {
                System.out.println("Payment failed of Rs " + amount);
            }
        }
        System.out.println("Total Successful Payments: " + successfulPayments);
        System.out.println("Final balance: " + balance);
    }

    static int calculateFee(int amount) {
        if (amount >= 500) {
            return 10;
        }
        return 0;
    }

    static boolean canPay(int balance, int totalAmount) {
        return totalAmount > 0 && balance >= totalAmount;
    }

    static int deduct(int balance, int totalAmount) {
        return balance - totalAmount;
    }

    static void printReceipt(int amount, int fee, int balance) {
        System.out.println("Amount: " + amount + " Fee: " + fee + " Balance: " + balance);
    }

}
