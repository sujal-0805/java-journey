public class WalletPayments {
    public static void main(String[] args) {
        int walletBalance = 1000;
        int successfulPayments = 0;
        for (int i = 1; i <= 5; i++) {
            int paymentAmount = i * 100;
            if (walletBalance >= paymentAmount) {
                walletBalance = walletBalance - paymentAmount;
                System.out.print("Payment Paid: " + paymentAmount);
                System.out.println(" Balance left: " + walletBalance);
                System.out.println("Paid Transaction no: " + i);
                successfulPayments++;
            } else {
                System.out.println("Insufficient Balance: " + walletBalance);
                System.out.println("Payment Amount Failed: " + paymentAmount);
            }
        }
        System.out.println("Total Successful Payments: " + successfulPayments);
        System.out.println("Remaining Balance: " + walletBalance);


        int correctPin = 4321;
        int enteredPin = 4318;
        int attemptsLeft = 3;
        boolean isVerified = false;
        while (attemptsLeft > 0 && !isVerified) {
            if (enteredPin == correctPin) {
                System.out.println("Access Granted");
                isVerified = true;
            } else {
                attemptsLeft--;
                enteredPin++;
            }
        }
        if (attemptsLeft == 0) {
            System.out.println("Account locked");
        }
    }
}
